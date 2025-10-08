package yc2;

import com.tencent.tmassistantsdk.downloadclient.TMAssistantDownloadSDKClientBase;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class r2 {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ r2[] f434482d;

    static {
        r2[] r2VarArr = {new r2("EXPOSE", 0, 1), new r2("CLICK", 1, 2), new r2("START", 2, 3), new r2(TMAssistantDownloadSDKClientBase.CONNTECTSTATE_FINISH, 3, 4), new r2("CLOSE_CAMERA", 4, 5)};
        f434482d = r2VarArr;
        wh5.b.a(r2VarArr);
    }

    public r2(String str, int i16, int i17) {
    }

    public static r2 valueOf(String str) {
        return (r2) Enum.valueOf(r2.class, str);
    }

    public static r2[] values() {
        return (r2[]) f434482d.clone();
    }
}
