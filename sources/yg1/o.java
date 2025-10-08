package yg1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class o {

    /* renamed from: d, reason: collision with root package name */
    public static final o f436615d;

    /* renamed from: e, reason: collision with root package name */
    public static final o f436616e;

    /* renamed from: f, reason: collision with root package name */
    public static final o f436617f;

    /* renamed from: g, reason: collision with root package name */
    public static final o f436618g;

    /* renamed from: h, reason: collision with root package name */
    public static final o f436619h;

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ o[] f436620i;

    static {
        o oVar = new o("SUCCESS", 0);
        f436615d = oVar;
        o oVar2 = new o("PATH_ERROR", 1);
        f436616e = oVar2;
        o oVar3 = new o("META_CORRUPTED", 2);
        f436617f = oVar3;
        o oVar4 = new o("PERMISSION_DENIED", 3);
        f436618g = oVar4;
        o oVar5 = new o("GENERAL_ERROR", 4);
        f436619h = oVar5;
        o[] oVarArr = {oVar, oVar2, oVar3, oVar4, oVar5};
        f436620i = oVarArr;
        wh5.b.a(oVarArr);
    }

    public o(String str, int i16) {
    }

    public static o valueOf(String str) {
        return (o) Enum.valueOf(o.class, str);
    }

    public static o[] values() {
        return (o[]) f436620i.clone();
    }
}
