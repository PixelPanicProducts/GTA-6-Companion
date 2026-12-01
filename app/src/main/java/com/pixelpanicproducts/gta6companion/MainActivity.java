package com.pixelpanicproducts.gta6companion;
import android.app.Activity;
import android.os.Bundle;
import android.webkit.*;
import android.content.Intent;
import android.net.Uri;
public class MainActivity extends Activity {
 private WebView web;
 @Override public void onCreate(Bundle state) {
 super.onCreate(state);
 web = new WebView(this);
 web.setBackgroundColor(0xff101018);
 setContentView(web);
 web.setOnApplyWindowInsetsListener((v,insets)->{if(android.os.Build.VERSION.SDK_INT>=30){android.graphics.Insets i=insets.getInsets(android.view.WindowInsets.Type.systemBars());v.setPadding(i.left,i.top,i.right,i.bottom);}return insets;});
 web.setWebChromeClient(new WebChromeClient());
 web.getSettings().setAllowFileAccess(true);
 web.getSettings().setJavaScriptEnabled(true);
 web.getSettings().setDomStorageEnabled(true);
 web.getSettings().setAllowFileAccessFromFileURLs(false);
 web.getSettings().setAllowUniversalAccessFromFileURLs(false);
 web.setWebViewClient(new WebViewClient(){
 @Override public boolean shouldOverrideUrlLoading(WebView v, WebResourceRequest r){
 Uri u=r.getUrl(); String s=u.getScheme();
 if ("http".equals(s)||"https".equals(s)){try{startActivity(new Intent(Intent.ACTION_VIEW,u));}catch(Exception ignored){} return true;}
 return !"file".equals(s);
 }});
 try(java.io.InputStream in=getAssets().open("index.html")) {
 if(in.read()==-1) throw new java.io.IOException("Empty guide");
 web.loadUrl("file:///android_asset/index.html");
 } catch(java.io.IOException e) { web.loadData("<h2>Guide fehlt</h2><p>Die Buchdatei wurde nicht in die APK eingebunden.</p>","text/html","UTF-8"); }
 }
 @Override public void onBackPressed(){if(web.canGoBack())web.goBack();else super.onBackPressed();}
}