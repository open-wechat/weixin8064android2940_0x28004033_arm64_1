package y82;

/* loaded from: classes3.dex */
public final class e extends Enum {

    /* renamed from: d */
    public static final e f432861d;

    /* renamed from: e */
    public static final e f432862e;

    /* renamed from: f */
    public static final /* synthetic */ e[] f432863f;

    static {
        e eVar = new e("Score_Init_Error", 0);
        f432861d = eVar;
        e eVar2 = new e("Bgm_Play_Error", 1);
        f432862e = eVar2;
        e[] eVarArr = {eVar, eVar2};
        f432863f = eVarArr;
        wh5.b.a(eVarArr);
    }

    public e(String str, int i16) {
        super(str, i16);
    }

    public static e valueOf(String str) {
        return (e) Enum.valueOf(e.class, str);
    }

    public static e[] values() {
        return (e[]) f432863f.clone();
    }
}
