package za2;

import android.widget.TextView;
import com.tencent.mm.sdk.platformtools.m2;
import md2.k4;
import oh5.f0;
import ud2.i2;

/* loaded from: classes14.dex */
public final class n extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f443092d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(o oVar) {
        super(0);
        this.f443092d = oVar;
    }

    @Override // di5.a
    public Object invoke() {
        o oVar = this.f443092d;
        m2.j(oVar.getTAG(), "showContent bindMicUser:" + oVar.getBindLinkMicUser() + " isAnchor:" + k4.f304092a.A1() + " bindMicUserIsSelf:" + oVar.E(), null);
        xd2.p bindLinkMicUser = oVar.getBindLinkMicUser();
        if (bindLinkMicUser != null) {
            oVar.v(oVar.getFinderLiveVideoLinkBottomBarName());
            if (!bindLinkMicUser.f422726h) {
                oVar.u(oVar.getFinderLiveVideoLinkBottomBarUserLevel(), i2.f372284g);
            }
            oVar.f(bindLinkMicUser.f422732n, bindLinkMicUser.f422740v, false);
            oVar.s(oVar.getMicTagTextView());
            TextView finderLiveMicHeartText = oVar.getFinderLiveMicHeartText();
            if (finderLiveMicHeartText != null) {
                oVar.M(finderLiveMicHeartText);
                if (oVar.z()) {
                    oVar.setTouchDelegate(finderLiveMicHeartText);
                    finderLiveMicHeartText.setOnClickListener(oVar);
                }
            }
        }
        return f0.f319900a;
    }
}
