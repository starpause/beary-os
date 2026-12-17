package com.beary.os;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.webkit.*;
import java.io.IOException;

public final class MainActivity extends Activity {
    private WebView page;
    private ValueCallback<Uri[]> pending;

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        page = new WebView(this);
        WebSettings settings = page.getSettings();
        settings.setAllowFileAccess(false);
        settings.setAllowContentAccess(false);
        settings.setBlockNetworkLoads(true);
        settings.setDomStorageEnabled(true);
        settings.setJavaScriptEnabled(true);
        page.setWebViewClient(new WebViewClient() {
            @Override public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) {
                return true;
            }

            @Override public WebResourceResponse shouldInterceptRequest(WebView view, WebResourceRequest request) {
                Uri url = request.getUrl();
                String path = url.getPath();
                if ("https".equals(url.getScheme()) && "preview.invalid".equals(url.getAuthority())
                        && path != null && path.matches("/(launcher|beary-gal)/[a-zA-Z0-9-]+[.](html|png|js|ttf)")) {
                    String mime = path.endsWith(".png") ? "image/png" :
                            path.endsWith(".ttf") ? "font/ttf" :
                            path.endsWith(".js") ? "application/javascript" : "text/html";
                    try {
                        return new WebResourceResponse(mime, null, getAssets().open(path.substring(1)));
                    } catch (IOException missing) {
                        // Missing assets must never fall through to the network.
                    }
                }
                return new WebResourceResponse("text/plain", "UTF-8", null);
            }
        });
        page.setWebChromeClient(new WebChromeClient() {
            @Override public boolean onShowFileChooser(WebView view, ValueCallback<Uri[]> callback,
                                                       FileChooserParams params) {
                if (pending != null) pending.onReceiveValue(null);
                pending = callback;
                Intent pick = new Intent(Intent.ACTION_OPEN_DOCUMENT).setType("image/*")
                        .addCategory(Intent.CATEGORY_OPENABLE).putExtra(Intent.EXTRA_LOCAL_ONLY, true);
                startActivityForResult(pick, 1);
                return true;
            }
        });
        setContentView(page);
        page.loadUrl("https://preview.invalid/launcher/index.html#empty");
    }

    @Override protected void onActivityResult(int request, int result, Intent data) {
        super.onActivityResult(request, result, data);
        if (request == 1 && pending != null) {
            Uri uri = result == RESULT_OK && data != null ? data.getData() : null;
            pending.onReceiveValue(uri != null && "content".equals(uri.getScheme()) ? new Uri[]{uri} : null);
            pending = null;
        }
    }

    @Override public void onBackPressed() {
        page.evaluateJavascript("window.previewBack && window.previewBack()", handled -> {
            if (!"true".equals(handled)) finish();
        });
    }

    @Override protected void onDestroy() {
        if (pending != null) pending.onReceiveValue(null);
        page.destroy();
        super.onDestroy();
    }
}
