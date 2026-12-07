package za.co.tyronsmith.huststrading;

import android.content.Context;
import android.os.Bundle;
import android.print.PrintAttributes;
import android.print.PrintDocumentAdapter;
import android.print.PrintManager;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import android.webkit.WebViewClient;

import com.getcapacitor.BridgeActivity;

public class MainActivity extends BridgeActivity {

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getBridge().getWebView().addJavascriptInterface(new PrintBridge(), "AndroidPrint");
    }

    private void doPrint(WebView v, String title) {
        PrintManager pm = (PrintManager) getSystemService(Context.PRINT_SERVICE);
        PrintDocumentAdapter ad = v.createPrintDocumentAdapter(title);
        pm.print(title, ad, new PrintAttributes.Builder().build());
    }

    private class PrintBridge {
        @JavascriptInterface
        public void print(final String title) {
            runOnUiThread(new Runnable() {
                public void run() { doPrint(getBridge().getWebView(), title); }
            });
        }

        @JavascriptInterface
        public void printHtml(final String html, final String title) {
            runOnUiThread(new Runnable() {
                public void run() {
                    final WebView w = new WebView(MainActivity.this);
                    w.setWebViewClient(new WebViewClient() {
                        @Override
                        public void onPageFinished(WebView view, String url) {
                            doPrint(view, title);
                        }
                    });
                    w.loadDataWithBaseURL(null, html, "text/html", "UTF-8", null);
                }
            });
        }
    }
}
