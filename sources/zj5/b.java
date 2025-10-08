package zj5;

/* loaded from: classes3.dex */
public final class b extends Enum {

    /* renamed from: d */
    public static final b f445358d;

    /* renamed from: e */
    public static final /* synthetic */ b[] f445359e;

    static {
        b bVar = new b("WARNING", 0);
        b bVar2 = new b("ERROR", 1);
        f445358d = bVar2;
        b[] bVarArr = {bVar, bVar2, new b("HIDDEN", 2)};
        f445359e = bVarArr;
        wh5.b.a(bVarArr);
    }

    public b(String str, int i16) {
        super(str, i16);
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) f445359e.clone();
    }
}
