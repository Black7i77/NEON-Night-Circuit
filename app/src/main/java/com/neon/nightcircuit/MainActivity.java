package com.neon.nightcircuit;

import android.app.Activity;
import android.os.Bundle;
import android.webkit.*;
import android.view.View;
import android.view.WindowManager;
import android.view.HapticFeedbackConstants;

public final class MainActivity extends Activity {
    private WebView web;
    private void immersive(){
        getWindow().getDecorView().setSystemUiVisibility(
            View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY | View.SYSTEM_UI_FLAG_FULLSCREEN |
            View.SYSTEM_UI_FLAG_HIDE_NAVIGATION | View.SYSTEM_UI_FLAG_LAYOUT_STABLE |
            View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN | View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION);
    }
    @Override public void onCreate(Bundle state){
        super.onCreate(state);
        immersive();
        web=new WebView(this);web.setBackgroundColor(0xff080615);
        WebSettings s=web.getSettings();s.setJavaScriptEnabled(true);s.setDomStorageEnabled(true);
        s.setAllowFileAccess(false);s.setAllowContentAccess(false);
        s.setAllowFileAccessFromFileURLs(false);s.setAllowUniversalAccessFromFileURLs(false);
        s.setBlockNetworkLoads(true);s.setMediaPlaybackRequiresUserGesture(true);
        web.setOverScrollMode(WebView.OVER_SCROLL_NEVER);
        web.setWebViewClient(new WebViewClient(){
            @Override public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request){return true;}
            @Override public boolean shouldOverrideUrlLoading(WebView view,String url){return true;}
        });
        web.addJavascriptInterface(new Bridge(),"NeonNative");
        setContentView(web);web.loadUrl("file:///android_asset/index.html");
    }
    @Override public void onWindowFocusChanged(boolean focus){super.onWindowFocusChanged(focus);if(focus)immersive();}
    @Override protected void onPause(){
        if(web!=null){web.evaluateJavascript("window.neonSuspend && window.neonSuspend(true)",null);web.onPause();}
        getWindow().clearFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);super.onPause();
    }
    @Override protected void onResume(){super.onResume();immersive();if(web!=null){web.onResume();web.evaluateJavascript("window.neonSuspend && window.neonSuspend(false)",null);}}
    @Override protected void onDestroy(){if(web!=null){web.removeJavascriptInterface("NeonNative");web.destroy();web=null;}super.onDestroy();}
    @Override public void onBackPressed(){
        if(web!=null)web.evaluateJavascript("window.neonBack ? window.neonBack() : false",new ValueCallback<String>(){
            @Override public void onReceiveValue(String result){if("false".equals(result))MainActivity.super.onBackPressed();}
        });else super.onBackPressed();
    }
    public final class Bridge {
        @JavascriptInterface public String load(){return getSharedPreferences("neon",MODE_PRIVATE).getString("profile","{}");}
        @JavascriptInterface public void save(String profile){
            if(profile!=null&&profile.length()<=50000)getSharedPreferences("neon",MODE_PRIVATE).edit().putString("profile",profile).apply();
        }
        @JavascriptInterface public void playState(final boolean active){runOnUiThread(new Runnable(){public void run(){
            if(active)getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
            else getWindow().clearFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
        }});}
        @JavascriptInterface public void haptic(final String kind){runOnUiThread(new Runnable(){public void run(){
            if(web!=null)web.performHapticFeedback("hit".equals(kind)?HapticFeedbackConstants.LONG_PRESS:HapticFeedbackConstants.KEYBOARD_TAP);
        }});}
    }
}
