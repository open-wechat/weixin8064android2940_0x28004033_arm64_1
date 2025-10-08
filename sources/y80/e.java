package y80;

import android.content.Context;
import android.view.View;
import android.view.ViewParent;
import androidx.appcompat.app.AppCompatActivity;
import bv4.w;
import com.tencent.mm.ui.component.UIComponentActivity;
import d05.z;
import java.util.HashMap;
import kotlin.jvm.internal.o;
import qo3.i;
import qo3.n;

@cv4.b
/* loaded from: classes4.dex */
public final class e extends w implements z80.e {
    public com.tencent.mm.protobuf.f Ba(int i16, View view) {
        n nVarB3;
        o.g(view, "view");
        Context context = view.getContext();
        o.f(context, "getContext(...)");
        com.tencent.mm.protobuf.f fVar = null;
        vo3.a aVar = context instanceof UIComponentActivity ? (vo3.a) z.f207384a.a((AppCompatActivity) context).a(vo3.a.class) : null;
        HashMap map = (aVar == null || (nVarB3 = aVar.B3(i16)) == null) ? null : (HashMap) ((oh5.n) ((qo3.g) nVarB3).f338442b).getValue();
        if (map != null && map.containsKey(String.valueOf(view.hashCode()))) {
            return (com.tencent.mm.protobuf.f) map.get(String.valueOf(view.hashCode()));
        }
        ViewParent parent = view.getParent();
        while (parent != null) {
            if (map != null && map.containsKey(String.valueOf(parent.hashCode()))) {
                break;
            }
            parent = parent.getParent();
        }
        if (map != null) {
            fVar = (com.tencent.mm.protobuf.f) map.get(String.valueOf(parent != null ? parent.hashCode() : 0));
        }
        return fVar;
    }

    public void Ca(Context context, qo3.o secData) {
        vo3.a aVar;
        o.g(context, "context");
        o.g(secData, "secData");
        if (context instanceof UIComponentActivity) {
            aVar = (vo3.a) z.f207384a.a((AppCompatActivity) context).a(vo3.a.class);
        } else {
            aVar = null;
        }
        if (aVar != null) {
            aVar.G3(secData);
        }
    }

    public com.tencent.mm.protobuf.f aa(Context context, int i16) {
        o.g(context, "context");
        vo3.a aVar = context instanceof UIComponentActivity ? (vo3.a) z.f207384a.a((AppCompatActivity) context).a(vo3.a.class) : null;
        if (aVar == null) {
            return null;
        }
        qo3.o oVarD3 = aVar.D3(i16);
        com.tencent.mm.protobuf.f fVarC = oVarD3 != null ? oVarD3.c() : null;
        if (fVarC instanceof com.tencent.mm.protobuf.f) {
            return fVarC;
        }
        return null;
    }

    public com.tencent.mm.protobuf.f da(Context context, int i16, Class clazz) {
        o.g(context, "context");
        o.g(clazz, "clazz");
        vo3.a aVar = context instanceof UIComponentActivity ? (vo3.a) z.f207384a.a((AppCompatActivity) context).a(vo3.a.class) : null;
        qo3.o oVarD3 = aVar != null ? aVar.D3(i16) : null;
        if (oVarD3 == null) {
            oVarD3 = new i(clazz, i16);
            vo3.a aVar2 = context instanceof UIComponentActivity ? (vo3.a) z.f207384a.a((AppCompatActivity) context).a(vo3.a.class) : null;
            if (aVar2 != null) {
                aVar2.G3(oVarD3);
            }
        }
        com.tencent.mm.protobuf.f fVarC = oVarD3.c();
        if (fVarC instanceof com.tencent.mm.protobuf.f) {
            return fVarC;
        }
        return null;
    }

    public n fa(Context context, int i16) {
        vo3.a aVar;
        o.g(context, "context");
        if (context instanceof UIComponentActivity) {
            aVar = (vo3.a) z.f207384a.a((AppCompatActivity) context).a(vo3.a.class);
        } else {
            aVar = null;
        }
        if (aVar != null) {
            return aVar.B3(i16);
        }
        return null;
    }

    public com.tencent.mm.protobuf.f ga(Context context, String activityName, int i16, Class clazz) {
        o.g(context, "context");
        o.g(activityName, "activityName");
        o.g(clazz, "clazz");
        vo3.a aVar = context instanceof UIComponentActivity ? (vo3.a) z.f207384a.a((AppCompatActivity) context).a(vo3.a.class) : null;
        qo3.o oVarD3 = aVar != null ? aVar.D3(i16) : null;
        if (oVarD3 == null) {
            oVarD3 = new qo3.a(activityName, clazz, i16, false);
            vo3.a aVar2 = context instanceof UIComponentActivity ? (vo3.a) z.f207384a.a((AppCompatActivity) context).a(vo3.a.class) : null;
            if (aVar2 != null) {
                aVar2.G3(oVarD3);
            }
        }
        com.tencent.mm.protobuf.f fVarC = oVarD3.c();
        if (fVarC instanceof com.tencent.mm.protobuf.f) {
            return fVarC;
        }
        return null;
    }

    public com.tencent.mm.protobuf.f ma(Context context, int i16, int i17, Class clazz) {
        vo3.a aVar;
        o.g(context, "context");
        o.g(clazz, "clazz");
        if (context instanceof UIComponentActivity) {
            aVar = (vo3.a) z.f207384a.a((AppCompatActivity) context).a(vo3.a.class);
        } else {
            aVar = null;
        }
        if (aVar != null) {
            return aVar.C3(i16, i17, clazz);
        }
        return null;
    }

    public com.tencent.mm.protobuf.f sa(Context context, int i16, int i17, Class clazz) {
        vo3.a aVar;
        o.g(context, "context");
        o.g(clazz, "clazz");
        if (context instanceof UIComponentActivity) {
            aVar = (vo3.a) z.f207384a.a((AppCompatActivity) context).a(vo3.a.class);
        } else {
            aVar = null;
        }
        if (aVar != null) {
            return aVar.C3(i16, i17, clazz);
        }
        return null;
    }

    public com.tencent.mm.protobuf.f ya(Context context, int i16, Class clazz) {
        qo3.o oVarD3;
        o.g(context, "context");
        o.g(clazz, "clazz");
        vo3.a aVar = context instanceof UIComponentActivity ? (vo3.a) z.f207384a.a((AppCompatActivity) context).a(vo3.a.class) : null;
        com.tencent.mm.protobuf.f fVarC = (aVar == null || (oVarD3 = aVar.D3(i16)) == null) ? null : oVarD3.c();
        if (fVarC instanceof com.tencent.mm.protobuf.f) {
            return fVarC;
        }
        return null;
    }
}
