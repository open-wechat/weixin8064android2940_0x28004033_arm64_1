package zb;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class c {

    /* renamed from: d, reason: collision with root package name */
    public static final c f443232d;

    /* renamed from: e, reason: collision with root package name */
    public static final c f443233e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ c[] f443234f;

    static {
        c cVar = new c("LOAD", 0);
        f443232d = cVar;
        c cVar2 = new c("PRELOAD", 1);
        f443233e = cVar2;
        c[] cVarArr = {cVar, cVar2};
        f443234f = cVarArr;
        wh5.b.a(cVarArr);
    }

    public c(String str, int i16) {
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) f443234f.clone();
    }
}
