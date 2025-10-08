package yy4;

import com.tencent.tmassistantsdk.downloadclient.TMAssistantDownloadSDKClientBase;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class k {

    /* renamed from: d, reason: collision with root package name */
    public static final k f440619d;

    /* renamed from: e, reason: collision with root package name */
    public static final k f440620e;

    /* renamed from: f, reason: collision with root package name */
    public static final k f440621f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ k[] f440622g;

    static {
        k kVar = new k("IDLE", 0);
        f440619d = kVar;
        k kVar2 = new k("RUNNING", 1);
        f440620e = kVar2;
        k kVar3 = new k(TMAssistantDownloadSDKClientBase.CONNTECTSTATE_FINISH, 2);
        f440621f = kVar3;
        k[] kVarArr = {kVar, kVar2, kVar3};
        f440622g = kVarArr;
        wh5.b.a(kVarArr);
    }

    public k(String str, int i16) {
    }

    public static k valueOf(String str) {
        return (k) Enum.valueOf(k.class, str);
    }

    public static k[] values() {
        return (k[]) f440622g.clone();
    }
}
