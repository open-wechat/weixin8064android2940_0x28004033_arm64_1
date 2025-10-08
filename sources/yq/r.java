package yq;

import android.os.Handler;

/* loaded from: classes12.dex */
public class r implements f {

    /* renamed from: a */
    public final /* synthetic */ s f438423a;

    public r(s sVar) {
        this.f438423a = sVar;
    }

    @Override // yq.f
    public void a() {
        onAnimationEnd();
    }

    @Override // yq.f
    public void b() {
    }

    @Override // yq.f
    public void onAnimationEnd() {
        this.f438423a.f438425e.f438428c.f61871v = true;
        new Handler().post(new q(this));
    }

    @Override // yq.f
    public void onAnimationStart() {
    }
}
