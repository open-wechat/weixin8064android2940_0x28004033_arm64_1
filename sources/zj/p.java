package zj;

import bv4.w;
import c70.j3;
import com.tencent.cso.CsoLoader;
import com.tencent.tinker.loader.app.TinkerApplication;
import kotlinx.coroutines.a2;
import kotlinx.coroutines.b2;
import kotlinx.coroutines.c1;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.y3;

@cv4.b
/* loaded from: classes11.dex */
public final class p extends w implements j3 {
    public String aa(int i16, boolean z16) {
        String name;
        int iLastIndexOf;
        if (i16 == 1001) {
            name = gp.d.class.getName();
        } else if (i16 != 1002) {
            switch (i16) {
                case 1:
                    name = d6.l.class.getName();
                    break;
                case 2:
                    name = f6.c.class.getName();
                    break;
                case 3:
                    name = u5.h.class.getName();
                    break;
                case 4:
                    name = u5.w.class.getName();
                    break;
                case 5:
                    name = sh5.b.class.getName();
                    break;
                case 6:
                    name = c1.class.getName();
                    break;
                case 7:
                    name = b2.class.getName();
                    break;
                case 8:
                    name = a2.class.getName();
                    break;
                case 9:
                    name = g1.class.getName();
                    break;
                case 10:
                    name = y3.class.getName();
                    break;
                case 11:
                    name = wd5.f.class.getName();
                    break;
                case 12:
                    name = CsoLoader.class.getName();
                    break;
                case 13:
                    name = TinkerApplication.class.getName();
                    break;
                default:
                    throw new IllegalStateException("Unknown retrace placeholder: " + i16);
            }
        } else {
            name = jk.w.class.getName();
        }
        return (!z16 || (iLastIndexOf = name.lastIndexOf(".")) < 0) ? name : name.substring(0, iLastIndexOf + 1);
    }
}
