package yc2;

import com.tenpay.android.wechat.PayuSecureEncrypt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class k2 {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ k2[] f434062d;

    static {
        k2[] k2VarArr = {new k2("PUBLIC_NUMBER", 0, "5"), new k2("SEARCH_1_SEARCH", 1, "6"), new k2("SEE_1_SEE", 2, "7"), new k2("GAME_CENTER", 3, "9"), new k2("LITTLE_APP", 4, "15"), new k2("DAILY_TIP", 5, PayuSecureEncrypt.ENCRYPT_VERSION_HASH), new k2("BRAND_SERVICE", 6, "341")};
        f434062d = k2VarArr;
        wh5.b.a(k2VarArr);
    }

    public k2(String str, int i16, String str2) {
    }

    public static k2 valueOf(String str) {
        return (k2) Enum.valueOf(k2.class, str);
    }

    public static k2[] values() {
        return (k2[]) f434062d.clone();
    }
}
