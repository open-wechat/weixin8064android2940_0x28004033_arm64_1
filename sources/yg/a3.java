package yg;

/* loaded from: classes11.dex */
public class a3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c3 f436294d;

    public a3(c3 c3Var) {
        this.f436294d = c3Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        c3 c3Var = this.f436294d;
        try {
            try {
                Number number = (Number) c3Var.f436332c.apply(c3Var);
                if (!number.equals(c3.f436329o)) {
                    c3Var.f436340k = number.doubleValue();
                    int i16 = c3Var.f436336g + 1;
                    c3Var.f436336g = i16;
                    double d16 = c3Var.f436343n * (i16 - 1);
                    double d17 = c3Var.f436340k;
                    c3Var.f436343n = (d16 + d17) / i16;
                    if (c3Var.f436339j == Double.MIN_VALUE) {
                        c3Var.f436339j = d17;
                        c3Var.f436341l = d17;
                        c3Var.f436342m = d17;
                    } else {
                        if (d17 > c3Var.f436341l) {
                            c3Var.f436341l = d17;
                        }
                        if (d17 < c3Var.f436342m) {
                            c3Var.f436342m = d17;
                        }
                    }
                }
                if (c3Var.f436334e) {
                    return;
                }
            } catch (Exception e16) {
                vi.j.d("Matrix.battery.Sampler", e16, "onSamplingFailed: " + e16, new Object[0]);
                if (c3Var.f436334e) {
                    return;
                }
            }
            c3Var.f436331b.postDelayed(this, c3Var.f436335f);
        } catch (Throwable th6) {
            if (!c3Var.f436334e) {
                c3Var.f436331b.postDelayed(this, c3Var.f436335f);
            }
            throw th6;
        }
    }
}
