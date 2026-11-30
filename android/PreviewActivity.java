package it.atleticosanlorenzo.anteprima;

import android.app.Activity;
import android.os.Bundle;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;

import java.io.IOException;

public final class PreviewActivity extends Activity {
    private static final String APP_PAGE =
            "https://acosmonaut.github.io/DashboardAtletico/appletico-app.html";

    @Override public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WebView page = new WebView(this);
        page.getSettings().setJavaScriptEnabled(true);
        page.getSettings().setDomStorageEnabled(true);
        page.getSettings().setAllowFileAccess(false);
        setContentView(page);
        page.setWebViewClient(new WebViewClient() {
            @Override public WebResourceResponse shouldInterceptRequest(
                    WebView view, WebResourceRequest request) {
                if (request.isForMainFrame() && APP_PAGE.equals(request.getUrl().toString())) {
                    try {
                        return new WebResourceResponse("text/html", "UTF-8", getAssets().open("index.html"));
                    } catch (IOException error) {
                        throw new IllegalStateException("Appletico layout is missing from the APK", error);
                    }
                }
                return super.shouldInterceptRequest(view, request);
            }
        });
        page.loadUrl(APP_PAGE);
    }
}
