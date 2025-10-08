package y92;

import android.view.View;
import android.view.ViewGroup;
import java.util.List;

/* loaded from: classes3.dex */
public final class k extends androidx.viewpager.widget.a {

    /* renamed from: d */
    public final com.tencent.mm.plugin.finder.live.plugin.i f433072d;

    /* renamed from: e */
    public final xd2.p f433073e;

    /* renamed from: f */
    public final List f433074f;

    /* renamed from: g */
    public final q2 f433075g;

    public k(com.tencent.mm.plugin.finder.live.plugin.i basePlugin, xd2.p pVar, List pkTeamMembers, q2 panel) {
        kotlin.jvm.internal.o.g(basePlugin, "basePlugin");
        kotlin.jvm.internal.o.g(pkTeamMembers, "pkTeamMembers");
        kotlin.jvm.internal.o.g(panel, "panel");
        this.f433072d = basePlugin;
        this.f433073e = pVar;
        this.f433074f = pkTeamMembers;
        this.f433075g = panel;
    }

    @Override // androidx.viewpager.widget.a
    public void destroyItem(ViewGroup container, int i16, Object object) {
        kotlin.jvm.internal.o.g(container, "container");
        kotlin.jvm.internal.o.g(object, "object");
        container.removeView((View) object);
    }

    @Override // androidx.viewpager.widget.a
    public int getCount() {
        List list = this.f433074f;
        if (!list.isEmpty()) {
            return list.size();
        }
        return 1;
    }

    @Override // androidx.viewpager.widget.a
    public CharSequence getPageTitle(int i16) {
        List list = this.f433074f;
        if (!list.isEmpty()) {
            return ((xd2.p) list.get(i16)).f422722d;
        }
        xd2.p pVar = this.f433073e;
        if (pVar != null) {
            return pVar.f422722d;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:143:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x025c  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0260  */
    @Override // androidx.viewpager.widget.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object instantiateItem(android.view.ViewGroup r31, int r32) {
        /*
            Method dump skipped, instructions count: 630
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: y92.k.instantiateItem(android.view.ViewGroup, int):java.lang.Object");
    }

    @Override // androidx.viewpager.widget.a
    public boolean isViewFromObject(View view, Object object) {
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(object, "object");
        return kotlin.jvm.internal.o.b(view, object);
    }
}
