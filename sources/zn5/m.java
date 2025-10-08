package zn5;

/* loaded from: classes14.dex */
public abstract class m {

    /* renamed from: f */
    public static volatile tn5.e f446400f;

    /* renamed from: a */
    public static volatile tn5.b f446395a = new f();

    /* renamed from: d */
    public static volatile tn5.f f446398d = new g();

    /* renamed from: h */
    public static volatile tn5.e f446402h = new h();

    /* renamed from: e */
    public static volatile tn5.f f446399e = new i();

    /* renamed from: g */
    public static volatile tn5.e f446401g = new j();

    /* renamed from: i */
    public static volatile tn5.e f446403i = new k();

    /* renamed from: k */
    public static volatile tn5.e f446405k = new l();

    /* renamed from: j */
    public static volatile tn5.e f446404j = new c();

    /* renamed from: b */
    public static volatile tn5.e f446396b = new d();

    /* renamed from: c */
    public static volatile tn5.e f446397c = new e();

    public static void a(Throwable th6) {
        tn5.b bVar = f446395a;
        if (bVar != null) {
            try {
                ((f) bVar).call(th6);
                return;
            } catch (Throwable th7) {
                System.err.println("The onError handler threw an Exception. It shouldn't. => " + th7.getMessage());
                Thread threadCurrentThread = Thread.currentThread();
                threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, th7);
            }
        }
        Thread threadCurrentThread2 = Thread.currentThread();
        threadCurrentThread2.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread2, th6);
    }

    public static Throwable b(Throwable th6) {
        tn5.e eVar = f446403i;
        return eVar != null ? (Throwable) ((k) eVar).call(th6) : th6;
    }

    public static tn5.a c(tn5.a aVar) {
        tn5.e eVar = f446401g;
        return eVar != null ? (tn5.a) ((j) eVar).call(aVar) : aVar;
    }
}
