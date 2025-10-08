package yf3;

import android.content.DialogInterface;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes7.dex */
public class r4 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ vj.o f435891d;

    /* renamed from: e */
    public final /* synthetic */ b5 f435892e;

    public r4(b5 b5Var, vj.o oVar) {
        this.f435892e = b5Var;
        this.f435891d = oVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        vj.o oVar = this.f435891d;
        oVar.field_hadAlert = 1;
        oVar.field_brandFlag |= 4;
        this.f435892e.f(oVar, true);
    }
}
