package z65;

import com.tencent.tmassistantsdk.downloadclient.TMAssistantDownloadSDKClientBase;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes4.dex */
public final class o0 {

    /* renamed from: d, reason: collision with root package name */
    public static final o0 f442204d;

    /* renamed from: e, reason: collision with root package name */
    public static final o0 f442205e;

    /* renamed from: f, reason: collision with root package name */
    public static final o0 f442206f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ o0[] f442207g;

    static {
        o0 o0Var = new o0(TMAssistantDownloadSDKClientBase.CONNTECTSTATE_INIT, 0);
        o0 o0Var2 = new o0("NO_START", 1);
        f442204d = o0Var2;
        o0 o0Var3 = new o0("START", 2);
        f442205e = o0Var3;
        o0 o0Var4 = new o0("STOP", 3);
        f442206f = o0Var4;
        o0[] o0VarArr = {o0Var, o0Var2, o0Var3, o0Var4};
        f442207g = o0VarArr;
        wh5.b.a(o0VarArr);
    }

    public o0(String str, int i16) {
    }

    public static o0 valueOf(String str) {
        return (o0) Enum.valueOf(o0.class, str);
    }

    public static o0[] values() {
        return (o0[]) f442207g.clone();
    }
}
