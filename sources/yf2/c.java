package yf2;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.y1;
import java.util.List;
import kotlin.jvm.internal.o;

/* loaded from: classes9.dex */
public class c extends y1 {

    /* renamed from: i */
    public final List f435357i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(FragmentManager fm6, List fragments) {
        super(fm6, 0);
        o.g(fm6, "fm");
        o.g(fragments, "fragments");
        this.f435357i = fragments;
    }

    @Override // androidx.viewpager.widget.a
    public int getCount() {
        return this.f435357i.size();
    }

    @Override // androidx.fragment.app.y1
    public Fragment getItem(int i16) {
        return (Fragment) this.f435357i.get(i16);
    }
}
