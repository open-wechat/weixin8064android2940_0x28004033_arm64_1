package ys;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class r {

    /* renamed from: d, reason: collision with root package name */
    public static final r f439061d;

    /* renamed from: e, reason: collision with root package name */
    public static final r f439062e;

    /* renamed from: f, reason: collision with root package name */
    public static final r f439063f;

    /* renamed from: g, reason: collision with root package name */
    public static final r f439064g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ r[] f439065h;

    static {
        r rVar = new r("Success", 0);
        f439061d = rVar;
        r rVar2 = new r("Error", 1);
        r rVar3 = new r("PrepareError", 2);
        f439062e = rVar3;
        r rVar4 = new r("UploadError", 3);
        f439063f = rVar4;
        r rVar5 = new r("SendError", 4);
        f439064g = rVar5;
        r[] rVarArr = {rVar, rVar2, rVar3, rVar4, rVar5};
        f439065h = rVarArr;
        wh5.b.a(rVarArr);
    }

    public r(String str, int i16) {
    }

    public static r valueOf(String str) {
        return (r) Enum.valueOf(r.class, str);
    }

    public static r[] values() {
        return (r[]) f439065h.clone();
    }
}
