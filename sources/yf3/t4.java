package yf3;

import android.content.DialogInterface;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes7.dex */
public class t4 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ vj.o f435955d;

    /* renamed from: e */
    public final /* synthetic */ b5 f435956e;

    public t4(b5 b5Var, vj.o oVar) {
        this.f435956e = b5Var;
        this.f435955d = oVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        vj.o oVar = this.f435955d;
        oVar.field_hadAlert = 1;
        this.f435956e.f(oVar, false);
    }
}
