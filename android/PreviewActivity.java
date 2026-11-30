package it.atleticosanlorenzo.anteprima;

import android.app.Activity;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Button;
import android.widget.FrameLayout;

public final class PreviewActivity extends Activity {
    private static final String DASHBOARD = "https://acosmonaut.github.io/DashboardAtletico/";

    @Override public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WebView page = new WebView(this);
        page.getSettings().setJavaScriptEnabled(true);
        page.getSettings().setDomStorageEnabled(true);
        page.getSettings().setAllowFileAccess(false);
        FrameLayout content = new FrameLayout(this);
        content.addView(page, new FrameLayout.LayoutParams(
                FrameLayout.LayoutParams.MATCH_PARENT, FrameLayout.LayoutParams.MATCH_PARENT));
        Button retry = new Button(this);
        retry.setText("Dashboard non disponibile. Riprova");
        retry.setVisibility(View.GONE);
        retry.setOnClickListener(button -> {
            retry.setVisibility(View.GONE);
            page.setVisibility(View.VISIBLE);
            page.loadUrl(DASHBOARD);
        });
        content.addView(retry, new FrameLayout.LayoutParams(
                FrameLayout.LayoutParams.WRAP_CONTENT, FrameLayout.LayoutParams.WRAP_CONTENT, Gravity.CENTER));
        setContentView(content);
        page.setWebViewClient(new WebViewClient() {
            private void showRetry(WebView view, WebResourceRequest request) {
                if (request.isForMainFrame() && request.getUrl().toString().startsWith(DASHBOARD)) {
                    view.setVisibility(View.INVISIBLE);
                    retry.setVisibility(View.VISIBLE);
                }
            }

            @Override public void onReceivedError(
                    WebView view, WebResourceRequest request, WebResourceError error) {
                showRetry(view, request);
            }

            @Override public void onReceivedHttpError(
                    WebView view, WebResourceRequest request, WebResourceResponse error) {
                showRetry(view, request);
            }
        });
        page.loadUrl(DASHBOARD);
    }
}
