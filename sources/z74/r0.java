package z74;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes14.dex */
public final class r0 {

    /* renamed from: d, reason: collision with root package name */
    public static final r0 f442531d;

    /* renamed from: e, reason: collision with root package name */
    public static final r0 f442532e;

    /* renamed from: f, reason: collision with root package name */
    public static final r0 f442533f;

    /* renamed from: g, reason: collision with root package name */
    public static final r0 f442534g;

    /* renamed from: h, reason: collision with root package name */
    public static final r0 f442535h;

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ r0[] f442536i;

    static {
        r0 r0Var = new r0("TingPlatformStreamPlayerStateIdle", 0, 0);
        f442531d = r0Var;
        r0 r0Var2 = new r0("TingPlatformStreamPlayerStateInitialized", 1, 1);
        f442532e = r0Var2;
        r0 r0Var3 = new r0("TingPlatformStreamPlayerStatePlaying", 2, 2);
        f442533f = r0Var3;
        r0 r0Var4 = new r0("TingPlatformStreamPlayerStatePaused", 3, 3);
        f442534g = r0Var4;
        r0 r0Var5 = new r0("TingPlatformStreamPlayerStateEnded", 4, 4);
        f442535h = r0Var5;
        r0[] r0VarArr = {r0Var, r0Var2, r0Var3, r0Var4, r0Var5};
        f442536i = r0VarArr;
        wh5.b.a(r0VarArr);
    }

    public r0(String str, int i16, int i17) {
    }

    public static r0 valueOf(String str) {
        return (r0) Enum.valueOf(r0.class, str);
    }

    public static r0[] values() {
        return (r0[]) f442536i.clone();
    }
}
