package yd5;

/* loaded from: classes11.dex */
public class e implements de5.h {

    /* renamed from: d */
    public final /* synthetic */ a f435023d;

    /* renamed from: e */
    public final /* synthetic */ g f435024e;

    public e(g gVar, a aVar) {
        this.f435024e = gVar;
        this.f435023d = aVar;
    }

    @Override // de5.h, de5.g
    public String getKey() {
        return this.f435023d.toString();
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.f435024e.f435032e.f435028a = this.f435023d.a(this.f435024e.f435028a);
            this.f435024e.f435032e.c(this.f435024e.f435032e.f435030c);
            this.f435024e.a();
        } catch (Throwable th6) {
            try {
                a aVarD = this.f435024e.d();
                if (aVarD == null) {
                    throw th6;
                }
                Object objA = aVarD.a(th6);
                g gVar = this.f435024e;
                while (gVar.f435032e != null) {
                    gVar = gVar.f435032e;
                }
                gVar.f435028a = objA;
            } finally {
                g gVar2 = this.f435024e;
                gVar2.getClass();
                while (gVar2 != null) {
                    gVar2.a();
                    gVar2 = gVar2.f435032e;
                }
                this.f435024e.f435032e = null;
                this.f435024e.f435031d = null;
                this.f435024e.f435030c = null;
                this.f435024e.getClass();
            }
        }
    }
}
