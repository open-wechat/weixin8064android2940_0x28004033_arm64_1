package yl2;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;
import nt0.w1;
import xo2.g;

/* loaded from: classes7.dex */
public final class d extends l44.c {
    @Override // l44.c
    public String b(Context context) {
        o.g(context, "context");
        String string = context.getString(R.string.f8e);
        o.f(string, "getString(...)");
        return string;
    }

    @Override // l44.c
    public void f(Context context, l44.b state, l44.a aVar) {
        o.g(context, "context");
        o.g(state, "state");
        if (aVar == null) {
            return;
        }
        aVar.f295742i.setVisibility(8);
        tn0.e eVar = (tn0.e) aVar.f295734a.x(tn0.e.class);
        boolean zEquals = w1.s().equals(aVar.f295739f);
        StringBuilder sb6 = new StringBuilder("onFill, state:");
        sb6.append(state);
        sb6.append(", type:");
        sb6.append(eVar != null ? Integer.valueOf(eVar.f365977d) : null);
        sb6.append(", isWard:");
        sb6.append(zEquals);
        m2.j("FinderLimitAuthorizationFiller", sb6.toString(), null);
        if (eVar != null) {
            int i16 = eVar.f365977d;
            g gVar = g.f425724a;
            if (i16 == 5) {
                if (zEquals) {
                    int iC = gVar.c() / 60;
                    Context context2 = aVar.f295740g.getContext();
                    int iOrdinal = state.ordinal();
                    if (iOrdinal == 0) {
                        aVar.f295741h.setText(context2.getResources().getString(R.string.f47958f74, Integer.valueOf(iC), Integer.valueOf(iC)));
                        return;
                    }
                    if (iOrdinal == 1) {
                        aVar.f295741h.setText(context2.getResources().getString(R.string.f76));
                        return;
                    } else if (iOrdinal == 2) {
                        aVar.f295741h.setText(context2.getResources().getString(R.string.f47955f71, Integer.valueOf(iC), Integer.valueOf(iC)));
                        return;
                    } else {
                        if (iOrdinal != 3) {
                            return;
                        }
                        aVar.f295741h.setText(context2.getResources().getString(R.string.f47954f70, Integer.valueOf(iC)));
                        return;
                    }
                }
                int iC2 = gVar.c() / 60;
                Context context3 = aVar.f295740g.getContext();
                int iOrdinal2 = state.ordinal();
                if (iOrdinal2 == 0) {
                    aVar.f295740g.setText(context3.getResources().getString(R.string.f77));
                    aVar.f295741h.setText(context3.getResources().getString(R.string.f47957f73, Integer.valueOf(iC2), Integer.valueOf(iC2)));
                    return;
                } else if (iOrdinal2 == 1) {
                    aVar.f295741h.setText(context3.getResources().getString(R.string.f76));
                    return;
                } else if (iOrdinal2 == 2) {
                    aVar.f295741h.setText(context3.getResources().getString(R.string.f47959f75, Integer.valueOf(iC2)));
                    return;
                } else {
                    if (iOrdinal2 != 3) {
                        return;
                    }
                    aVar.f295741h.setText(context3.getResources().getString(R.string.f6z, Integer.valueOf(iC2)));
                    return;
                }
            }
            if (i16 != 6) {
                return;
            }
            if (zEquals) {
                int iC3 = gVar.c() / 60;
                String str = gVar.b() + ":00";
                String str2 = "0" + gVar.a() + ":00";
                Context context4 = aVar.f295740g.getContext();
                int iOrdinal3 = state.ordinal();
                if (iOrdinal3 == 0) {
                    aVar.f295741h.setText(context4.getResources().getString(R.string.f6y, str, str2, Integer.valueOf(iC3)));
                    return;
                }
                if (iOrdinal3 == 1) {
                    aVar.f295741h.setText(context4.getResources().getString(R.string.f76));
                    return;
                } else if (iOrdinal3 == 2) {
                    aVar.f295741h.setText(context4.getResources().getString(R.string.f6v, str, str2, str, Integer.valueOf(iC3)));
                    return;
                } else {
                    if (iOrdinal3 != 3) {
                        return;
                    }
                    aVar.f295741h.setText(context4.getResources().getString(R.string.f6u, Integer.valueOf(iC3)));
                    return;
                }
            }
            int iC4 = gVar.c() / 60;
            String str3 = gVar.b() + ":00";
            String str4 = "0" + gVar.a() + ":00";
            Context context5 = aVar.f295740g.getContext();
            int iOrdinal4 = state.ordinal();
            if (iOrdinal4 == 0) {
                aVar.f295740g.setText(context5.getResources().getString(R.string.f77));
                aVar.f295741h.setText(context5.getResources().getString(R.string.f6x, str3, str4, Integer.valueOf(iC4)));
            } else if (iOrdinal4 == 1) {
                aVar.f295741h.setText(context5.getResources().getString(R.string.f76));
            } else if (iOrdinal4 == 2) {
                aVar.f295741h.setText(context5.getResources().getString(R.string.f47959f75, Integer.valueOf(iC4)));
            } else {
                if (iOrdinal4 != 3) {
                    return;
                }
                aVar.f295741h.setText(context5.getResources().getString(R.string.f6t, str3, Integer.valueOf(iC4)));
            }
        }
    }
}
