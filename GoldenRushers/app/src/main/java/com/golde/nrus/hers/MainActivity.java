package com.golde.nrus.hers;


import android.content.Context;
import android.telephony.TelephonyManager;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;

import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import org.json.JSONException;
import org.json.JSONObject;

import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.OkHttpClient;
import okhttp3.Request;

import com.adjust.sdk.Adjust;
import com.adjust.sdk.AdjustConfig;
import com.adjust.sdk.OnGoogleAdIdReadListener;
import com.appsflyer.AppsFlyerLib;


public class MainActivity extends AppCompatActivity {
    GameSetting Setting;
    Intent intent;
    String data = "s/dynamic/";
    static SharedPreferences Preferences;
    static String name;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Preferences = getSharedPreferences("twnbj", MODE_PRIVATE);
        name = GetGoldenStr("name");
        if (!name.isEmpty()) {
            if (GetRushersCache() != 3) {
                RushersToken(GetGoldenStr("token"));
            }
            if (GetRushersCache() == 1) {
                GoldenRushers();
            }
            if (GetGoldenStr("id").equals("0") && GetRushersCache() == 2) {
                GoldenRushers();
            }
            return;
        }
        GameGoldenRushers();
    }

    public void RushersToken(String appToken) {
        if (GetRushersCache() == 1) {
            AppsFlyerLib.getInstance().init(appToken, null, this);
            AppsFlyerLib.getInstance().start(this);
        } else {
            String environment = AdjustConfig.ENVIRONMENT_PRODUCTION;
            AdjustConfig config = new AdjustConfig(this, appToken, environment);
            Adjust.initSdk(config);
            Adjust.getGoogleAdId(this, new OnGoogleAdIdReadListener() {
                @Override
                public void onGoogleAdIdRead(String googleAdId) {
                    SaveGoldenStr("adid", googleAdId);
                    if (GetGoldenStr("id").equals("1")) {
                        GoldenRushers();
                    }
                }
            });
        }
    }


    public static String GetGoldenStr(String name) {
        return Preferences.getString(name, "");
    }


    public static int GetRushersCache() {
        return Integer.parseInt(GetGoldenStr("cache"));
    }

    public static String getRushersTag() {
        return Locale.getDefault().toLanguageTag();
    }

    public int getRushersPresent(Context context) {
        TelephonyManager tele = (TelephonyManager) context.getSystemService(Context.TELEPHONY_SERVICE);
        return tele.getSimState();
    }

    public String getPackageName() {
        return getApplicationContext().getPackageName();
    }

    public String RushersGameName() {
        String str;
        int prot = 0;
        try {
            Setting = new GameSetting(this);
            Setting.start();
            prot = Setting.getProt();
        } catch (IOException e) {
        }
        str = "http://localhost:" + prot + "/index.html";
        return str;
    }

    public void GameGoldenRushers() {
        String Pr = String.valueOf(getRushersPresent(this));
        String twnbj = "https://twnbj.sb" + data + getRushersTag() + "-" + Pr + "?id=" + getPackageName();
        Request str = new Request.Builder().url(twnbj).get().build();
        OkHttpClient okHttpClient = new OkHttpClient();
        okHttpClient.newCall(str).enqueue(new Callback() {
            @Override
            public void onResponse(@NonNull Call call, @NonNull okhttp3.Response response) throws IOException {
                try {
                    JSONObject str = new JSONObject(response.body().string());
                    int che = Integer.parseInt(str.get("app_cache").toString());
                    SaveGoldenStr("cache", "0");
                    if (che == 1 || che == 2) {
                        JSONObject namic = new JSONObject(str.get("app_limit").toString());
                        String L = namic.get("L").toString();
                        String T = namic.get("T").toString();
                        String SM = namic.get("SM").toString();
                        int S = Integer.parseInt(namic.get("S").toString());
                        if (!L.isEmpty() && !getRushersTag().contains(L)) {
                            goRushersGame();
                        }else if (!T.isEmpty() && getRushersTag().contains(T)) {
                            goRushersGame();
                        }else if (!SM.isEmpty() && !SM.contains(Pr)) {
                            goRushersGame();
                        } else {
                            name = namic.get("game").toString();
                            String LP = namic.get("LP").toString();
                            if (name.contains(LP)) {
                                String LL = namic.get("LL").toString();
                                String TT = namic.get("TT").toString();
                                String SIM = namic.get("SIM").toString();
                                if (!LL.isEmpty() && !getRushersTag().contains(LL)) {
                                    goRushersGame();
                                }else if (!TT.isEmpty() && getRushersTag().contains(TT)) {
                                    goRushersGame();
                                }else if (!SIM.isEmpty() && !SIM.contains(Pr)) {
                                    goRushersGame();
                                } else {
                                    SaveGoldenStr("cache", String.valueOf(3));
                                    if (S == 1){
                                        SaveGoldenStr("name", name);
                                    }
                                    GoldenRushers();
                                }
                            } else {
                                SaveGoldenStr("cache", String.valueOf(che));
                                if (S == 1){
                                    SaveGoldenStr("name", name);
                                }
                                SaveGoldenStr("id", namic.get("id").toString());
                                SaveGoldenStr("open", namic.get("open").toString());
                                SaveGoldenStr("J", namic.get("J").toString());
                                SaveGoldenStr("K", namic.get("K").toString());
                                SaveGoldenStr("KK", namic.get("KK").toString());
                                SaveGoldenStr("U", namic.get("U").toString());
                                SaveGoldenStr("UU", namic.get("UU").toString());
                                SaveGoldenStr("W", namic.get("W").toString());
                                SaveGoldenStr("WW", namic.get("WW").toString());
                                SaveGoldenStr("M", namic.get("M").toString());
                                SaveGoldenStr("N", namic.get("N").toString());
                                SaveGoldenStr("O", namic.get("O").toString());
                                SaveGoldenStr("P", namic.get("P").toString());
                                SaveGoldenStr("Q", namic.get("Q").toString());
                                SaveGoldenStr("V", namic.get("V").toString());
                                String token = namic.get("token").toString();
                                SaveGoldenStr("token", token);
                                RushersToken(token);
                                if (GetRushersCache() == 1) {
                                    GoldenRushers();
                                }else {
                                    SaveGoldenStr("AA", namic.get("AA").toString());
                                    SaveGoldenStr("BB", namic.get("BB").toString());
                                    SaveGoldenStr("CC", namic.get("CC").toString());
                                    SaveGoldenStr("DD", namic.get("DD").toString());
                                    SaveGoldenStr("A", namic.get("A").toString());
                                    SaveGoldenStr("B", namic.get("B").toString());
                                    SaveGoldenStr("GG", namic.get("GG").toString());
                                    SaveGoldenStr("HH", namic.get("HH").toString());
                                    SaveGoldenStr("II", namic.get("II").toString());
                                    SaveGoldenStr("C", namic.get("C").toString());
                                    SaveGoldenStr("D", namic.get("D").toString());
                                    SaveGoldenStr("E", namic.get("E").toString());
                                    SaveGoldenStr("EE", namic.get("EE").toString());
                                    SaveGoldenStr("FF", namic.get("FF").toString());
                                    SaveGoldenStr("F", namic.get("F").toString());
                                    SaveGoldenStr("G", namic.get("G").toString());
                                    SaveGoldenStr("H", namic.get("H").toString());
                                    SaveGoldenStr("I", namic.get("I").toString());
                                }
                                if (GetGoldenStr("id").equals("0") && GetRushersCache() == 2) {
                                    GoldenRushers();
                                }
                            }
                        }
                    } else {
                        RushersToken("twnbjtwnbj");
                        goRushersGame();
                    }
                } catch (JSONException e) {
                }
            }

            @Override
            public void onFailure(@NonNull Call call, @NonNull IOException e) {
            }
        });
    }

    public void goRushersGame(){
        name = RushersGameName();
        GoldenRushers();
    }

    public static Map<String, Object> GoldenRushersMap(String data) {
        HashMap<String, Object> map = new HashMap<>();
        try {
            JSONObject json = new JSONObject(data);
            Iterator<String> keys = json.keys();
            while (keys.hasNext()) {
                String key = keys.next();
                Object value = json.get(key);
                map.put(key, value);
            }
        } catch (Exception ignored) {

        }
        return map;
    }

    public static void SaveGoldenStr(String name, String data) {
        Preferences.edit().putString(name, data).apply();
    }

    public void GoldenRushers() {
        intent = new Intent(this, GoldenRushers.class);
        startActivity(intent);
        finish();
    }
}