package com.golde.nrus.hers;

import static com.golde.nrus.hers.MainActivity.GetGoldenStr;
import static com.golde.nrus.hers.MainActivity.GetRushersCache;
import static com.golde.nrus.hers.MainActivity.GoldenRushersMap;
import static com.golde.nrus.hers.MainActivity.name;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.util.Log;
import android.view.KeyEvent;

import androidx.appcompat.app.AppCompatActivity;

import com.adjust.sdk.Adjust;
import com.adjust.sdk.AdjustEvent;
import com.appsflyer.AppsFlyerLib;
import com.appsflyer.attribution.AppsFlyerRequestListener;

import android.view.View;
import android.view.WindowManager;
import android.webkit.DownloadListener;
import android.webkit.JavascriptInterface;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;

import java.util.Objects;
import java.util.Random;
import java.util.UUID;

public class GoldenRushers extends AppCompatActivity {
    Activity activity;
    Context sContext;
    WebView Golden;
    WebView Rushers;
    int limit;
    boolean unfold;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
        sContext = this;
        activity = this;
        limit = 1;
        unfold = false;
        ActivityInfo("");
        setContentView(R.layout.activity_main);
        Golden = findViewById(R.id.Golden);
        Rushers = findViewById(R.id.Rushers);
        GoldenSetting(Rushers);
        GoldenSetting(Golden);
        Golden.loadUrl(GetRushersStr());
    }

    public void GoldenSetting(WebView text){
        text.getSettings().setSupportZoom(true);
        text.getSettings().setDomStorageEnabled(true);
        text.getSettings().setUseWideViewPort(true);
        text.getSettings().setMixedContentMode(WebSettings.MIXED_CONTENT_ALWAYS_ALLOW);
        text.addJavascriptInterface(new GoldenMessage(), GetGoldenStr("M"));
        text.addJavascriptInterface(new GoldenMessage(), GetGoldenStr("N"));
        text.getSettings().setUserAgentString(getUseragent(sContext, GetGoldenStr("V"), getRushersUse()));
        text.getSettings().setJavaScriptEnabled(true);
        text.getSettings().setSupportMultipleWindows(false);
        text.setDownloadListener(new DownloadListener() {
            @Override
            public void onDownloadStart(String url, String userAgent, String contentDisposition, String mimetype, long contentLength) {
                int W = Integer.parseInt(GetGoldenStr("W"));
                if (W == 1){
                    unfoldView(url);
                }
                if (W == 2){
                    unfoldView(GetGoldenStr("WW"));
                }
            }
        });
        text.setWebViewClient(new WebViewClient() {
            @Override
            public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) {
                String toStr = request.getUrl().toString();
                try {
                    if (toStr.contains(GetGoldenStr("K")) || toStr.contains(GetGoldenStr("KK"))){
                        view.loadUrl(toStr);
                    }else {
                        if (unfold){
                            unfold = false;
                            view.loadUrl(toStr);
                            return true;
                        }else {
                            unfoldView(toStr);
                        }
                    }
                    return true;
                } catch (Exception e) {
                    return true;
                }
            }
        });
    }

    public void unfoldView(String str){
        Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(str));
        startActivity(intent);
    }


    public String getRushersUse() {
        UUID uuid = UUID.randomUUID();
        return uuid.toString();
    }


    public void ActivityInfo(String dir){
        if (GetGoldenStr("J").equals("1") || GetRushersCache() == 0 || dir.equals("L")){
            setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_LANDSCAPE);
            getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN, WindowManager.LayoutParams.FLAG_FULLSCREEN);
        }
    }


    public String GetRushersStr(){
        if (GetRushersCache() == 1 && GetGoldenStr("id").equals("1")){
            name = name+AppsFlyerLib.getInstance().getAppsFlyerUID(sContext);
        }else if (GetRushersCache() == 2 && GetGoldenStr("id").equals("1")){
            name = name+GetGoldenStr("adid");
        }
        if (GetGoldenStr("open").equals("1")){
            unfoldView(name);
            System.exit(1);
        }
        if (name.contains("random")){
            Random random = new Random();
            int randInt = random.nextInt();
            name = name+randInt;
        }
        return name;
    }
    class GoldenMessage {
        @JavascriptInterface
        public void adjustEvent(String name) {
            postMessage(name,"");
        }

        @JavascriptInterface
        public String callJava(String name, String data) {
            switch (name) {
                case "adjustlogEvent":
                    adjustlogEvent(data);
                case "getPackageName":
                    return getPackageName();
                case "getApkVersion":
                    return "1.0.0";
                case "getPlatformVersion":
                    return "1.0.0";
                case "getDeviceId":
                    String androidId = Settings.Secure.getString(getContentResolver(), Settings.Secure.ANDROID_ID);
                    return androidId;
                case "getAdvertisingId":
                    return GetGoldenStr("adid");
                case "setOrientation":
                    if (GoldenRushersMap(data).get("dir").equals("V")){
                        setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_SENSOR_PORTRAIT);
                    }else {
                        ActivityInfo("L");
                    }
                default:
                    Log.e("TAG", "callJava error, methon: " + name);
                    break;
            }
            return "";
        }

        public void adjustlogEvent(String data) {
            String tObjData = Objects.requireNonNull(GoldenRushersMap(data).get("tObjData")).toString();
            String tCurrencyType = Objects.requireNonNull(GoldenRushersMap(data).get("tCurrencyType")).toString();
            String typetoken = Objects.requireNonNull(GoldenRushersMap(data).get("typetoken")).toString();
            AdjustEvent adjustEvent = new AdjustEvent(typetoken);
            if(!tCurrencyType.equals("")) {
                adjustEvent.setRevenue(Double.valueOf(tObjData), tCurrencyType);
            }
            Adjust.trackEvent(adjustEvent);
        }

        @JavascriptInterface
        public void adjustEvent(String name, String data) {
            postMessage(name,data);
        }

        @JavascriptInterface
        public void openWebView(String paramString) {
            unfold = true;
            activity.runOnUiThread(new Runnable() {
                @Override
                public void run() {
                    limit = 2;
                    Golden.onPause();
                    Golden.setVisibility(View.INVISIBLE);
                    Rushers.setVisibility(View.VISIBLE);
                    Rushers.onResume();
                    Rushers.loadUrl(paramString);
                }
            });
        }

        @JavascriptInterface
        public void eventTracker(String name, String data) {
            postMessage(name, data);
        }

        @JavascriptInterface
        public void postMessage(String name, String data) {
            if(name.contains(GetGoldenStr("O")) || name.contains(GetGoldenStr("P"))){
                unfoldView(GoldenRushersMap(data).get(GetGoldenStr("Q")).toString());
            }else if(name.contains(GetGoldenStr("U"))){
                unfoldView(GetGoldenStr("UU"));
            }else {
                if (GetRushersCache() == 2){
                    String str = "";
                    if (name.equals(GetGoldenStr("AA"))){
                        str = GetGoldenStr("A");
                    }else if (name.equals(GetGoldenStr("BB"))){
                        str = GetGoldenStr("B");
                    }else if (name.equals(GetGoldenStr("CC"))){
                        str = GetGoldenStr("C");
                    }else if (name.equals(GetGoldenStr("DD"))){
                        str = GetGoldenStr("D");
                    }else if (name.equals(GetGoldenStr("EE"))){
                        str = GetGoldenStr("E");
                    }else if (name.equals(GetGoldenStr("FF"))){
                        str = GetGoldenStr("F");
                    }else if (name.equals(GetGoldenStr("GG"))){
                        str = GetGoldenStr("G");
                    }else if (name.equals(GetGoldenStr("HH"))){
                        str = GetGoldenStr("H");
                    }else if (name.equals(GetGoldenStr("II"))){
                        str = GetGoldenStr("I");
                    }
                    AdjustEvent event = new AdjustEvent(str);
                    Adjust.trackEvent(event);
                }else {
                    AppsFlyerLib.getInstance().logEvent(sContext, name, GoldenRushersMap(data), new AppsFlyerRequestListener() {
                        @Override
                        public void onSuccess() {
                            Log.d("LOG_TAG", "Event sent successfully");
                        }

                        @Override
                        public void onError(int i, String s) {
                            Log.d("LOG_TAG", "Event failed to be sent:\n" +
                                    "Error code: " + i + "\n"
                                    + "Error description: " + s);
                        }
                    });
                }

            }
        }
    }


    public static String getUseragent(final Context context, String version, String uuid) {
        String userAgent;
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.JELLY_BEAN_MR1) {
            try {
                userAgent = WebSettings.getDefaultUserAgent(context);
            } catch (Exception e) {
                userAgent = System.getProperty("http.agent");
            }
        } else {
            userAgent = System.getProperty("http.agent");
        }
        final StringBuilder sb = new StringBuilder();
        assert userAgent != null;
        for (int i = 0, length = userAgent.length(); i < length; i++) {
            char c = userAgent.charAt(i);
            if (c <= '\u001f' || c >= '\u007f') {
                sb.append(String.format("\\u%04x", (int) c));
            } else {
                sb.append(c);
            }
        }
        String replace = sb.toString().replace("; wv", "; xx-xx");
        return String.format("%s/%s AppShellVer:%s UUID/%s", replace, Build.BRAND, version, uuid);
    }

    @Override
    public boolean onKeyDown(int keyCode, KeyEvent Key) {
        if (keyCode == 4 && Key.getRepeatCount() == 0) {
            if (limit == 2){
                activity.runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        limit = 1;
                        Rushers.onPause();
                        Rushers.setVisibility(View.INVISIBLE);
                        Golden.setVisibility(View.VISIBLE);
                        Golden.onResume();
                    }
                });
            }else {
                if (Golden.canGoBack()) {
                    Golden.goBack();
                }
            }
            return true;
        }
        return super.onKeyDown(keyCode, Key);
    }

}