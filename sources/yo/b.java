package yo;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes4.dex */
public final class b {

    /* renamed from: d, reason: collision with root package name */
    public static final b f437938d;

    /* renamed from: e, reason: collision with root package name */
    public static final b f437939e;

    /* renamed from: f, reason: collision with root package name */
    public static final b f437940f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ b[] f437941g;

    static {
        b bVar = new b("IDLE", 0);
        f437938d = bVar;
        b bVar2 = new b("ALL_OLD", 1);
        f437939e = bVar2;
        b bVar3 = new b("NEW", 2);
        f437940f = bVar3;
        b[] bVarArr = {bVar, bVar2, bVar3};
        f437941g = bVarArr;
        wh5.b.a(bVarArr);
    }

    public b(String str, int i16) {
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) f437941g.clone();
    }
}
