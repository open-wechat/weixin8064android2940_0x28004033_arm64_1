package zd2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class f {

    /* renamed from: d, reason: collision with root package name */
    public static final f f443757d;

    /* renamed from: e, reason: collision with root package name */
    public static final f f443758e;

    /* renamed from: f, reason: collision with root package name */
    public static final f f443759f;

    /* renamed from: g, reason: collision with root package name */
    public static final f f443760g;

    /* renamed from: h, reason: collision with root package name */
    public static final f f443761h;

    /* renamed from: i, reason: collision with root package name */
    public static final f f443762i;

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ f[] f443763m;

    static {
        f fVar = new f("IDLE", 0, 1);
        f443757d = fVar;
        f fVar2 = new f("STARTUP_VIDEO_PLAYING", 1, 2);
        f443758e = fVar2;
        f fVar3 = new f("STARTUP_VIDEO_COMPLETE", 2, 3);
        f443759f = fVar3;
        f fVar4 = new f("LIVING_VIDEO_PLAYING", 3, 4);
        f443760g = fVar4;
        f fVar5 = new f("LIVING_VIDEO_COMPLETE", 4, 5);
        f443761h = fVar5;
        f fVar6 = new f("STARTUP_VIDEO_PLAYING_FIRST_FRAME", 5, 6);
        f443762i = fVar6;
        f[] fVarArr = {fVar, fVar2, fVar3, fVar4, fVar5, fVar6};
        f443763m = fVarArr;
        wh5.b.a(fVarArr);
    }

    public f(String str, int i16, int i17) {
    }

    public static f valueOf(String str) {
        return (f) Enum.valueOf(f.class, str);
    }

    public static f[] values() {
        return (f[]) f443763m.clone();
    }
}
