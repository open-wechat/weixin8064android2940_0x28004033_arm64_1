package zf1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes14.dex */
public final class p {

    /* renamed from: e, reason: collision with root package name */
    public static final p f444580e;

    /* renamed from: f, reason: collision with root package name */
    public static final p f444581f;

    /* renamed from: g, reason: collision with root package name */
    public static final p f444582g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ p[] f444583h;

    /* renamed from: d, reason: collision with root package name */
    public final int f444584d;

    static {
        p pVar = new p("kStatus_Default", 0, 0);
        f444580e = pVar;
        p pVar2 = new p("kStatus_Success", 1, 1);
        f444581f = pVar2;
        p pVar3 = new p("kStatus_Failed", 2, 2);
        f444582g = pVar3;
        p[] pVarArr = {pVar, pVar2, pVar3};
        f444583h = pVarArr;
        wh5.b.a(pVarArr);
    }

    public p(String str, int i16, int i17) {
        this.f444584d = i17;
    }

    public static p valueOf(String str) {
        return (p) Enum.valueOf(p.class, str);
    }

    public static p[] values() {
        return (p[]) f444583h.clone();
    }
}
