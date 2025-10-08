package zh0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class c {

    /* renamed from: d, reason: collision with root package name */
    public static final c f444793d;

    /* renamed from: e, reason: collision with root package name */
    public static final c f444794e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ c[] f444795f;

    static {
        c cVar = new c("HEIGHT_FULL", 0);
        f444793d = cVar;
        c cVar2 = new c("WIDTH_FULL", 1);
        f444794e = cVar2;
        c[] cVarArr = {cVar, cVar2};
        f444795f = cVarArr;
        wh5.b.a(cVarArr);
    }

    public c(String str, int i16) {
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) f444795f.clone();
    }
}
