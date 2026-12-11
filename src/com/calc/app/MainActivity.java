package com.calc.app;
import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.os.Bundle;
import android.webkit.JavascriptInterface;
import android.webkit.WebSettings;
import android.webkit.WebView;
public class MainActivity extends Activity {
  private WebView w;
  public class Bridge {
    @JavascriptInterface public void copy(String t) {
      ClipboardManager c = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
      c.setPrimaryClip(ClipData.newPlainText("result", t));
    }
  }
  @Override protected void onCreate(Bundle b) {
    super.onCreate(b);
    w = new WebView(this);
    WebSettings s = w.getSettings();
    s.setJavaScriptEnabled(true);
    s.setDomStorageEnabled(true);
    s.setTextZoom(100);
    w.setOverScrollMode(WebView.OVER_SCROLL_NEVER);
    w.addJavascriptInterface(new Bridge(), "Android");
    setContentView(w);
    if (b != null) w.restoreState(b); else w.loadUrl("file:///android_asset/index.html");
  }
  @Override protected void onSaveInstanceState(Bundle o) { super.onSaveInstanceState(o); w.saveState(o); }
}
