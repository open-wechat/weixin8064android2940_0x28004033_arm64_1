package yc2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class m3 {

    /* renamed from: e, reason: collision with root package name */
    public static final m3 f434128e;

    /* renamed from: f, reason: collision with root package name */
    public static final m3 f434129f;

    /* renamed from: g, reason: collision with root package name */
    public static final m3 f434130g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ m3[] f434131h;

    /* renamed from: d, reason: collision with root package name */
    public final int f434132d;

    static {
        m3 m3Var = new m3("LIVE_NO_SHOP_PERMIT", 0, 1);
        f434128e = m3Var;
        m3 m3Var2 = new m3("LIVE_SHOP_PERMIT_NO_SMALL_STORE", 1, 2);
        f434129f = m3Var2;
        m3 m3Var3 = new m3("LIVE_SHOP_PERMIT_SMALL_STORE", 2, 3);
        f434130g = m3Var3;
        m3[] m3VarArr = {m3Var, m3Var2, m3Var3};
        f434131h = m3VarArr;
        wh5.b.a(m3VarArr);
    }

    public m3(String str, int i16, int i17) {
        this.f434132d = i17;
    }

    public static m3 valueOf(String str) {
        return (m3) Enum.valueOf(m3.class, str);
    }

    public static m3[] values() {
        return (m3[]) f434131h.clone();
    }
}
