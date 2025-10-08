package yo;

import com.tencent.tmassistantsdk.downloadclient.TMAssistantDownloadSDKClientBase;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes4.dex */
public final class c {

    /* renamed from: d, reason: collision with root package name */
    public static final c f437945d;

    /* renamed from: e, reason: collision with root package name */
    public static final c f437946e;

    /* renamed from: f, reason: collision with root package name */
    public static final c f437947f;

    /* renamed from: g, reason: collision with root package name */
    public static final c f437948g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ c[] f437949h;

    static {
        c cVar = new c(TMAssistantDownloadSDKClientBase.CONNTECTSTATE_INIT, 0);
        f437945d = cVar;
        c cVar2 = new c("RUNNING", 1);
        f437946e = cVar2;
        c cVar3 = new c("LAST_CLUSTER", 2);
        f437947f = cVar3;
        c cVar4 = new c("STOP", 3);
        f437948g = cVar4;
        c[] cVarArr = {cVar, cVar2, cVar3, cVar4};
        f437949h = cVarArr;
        wh5.b.a(cVarArr);
    }

    public c(String str, int i16) {
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) f437949h.clone();
    }
}
