package yj4;

import android.os.Bundle;
import com.tencent.mm.pluginsdk.permission.AbsRequestFloatWindowPermissionDialog;
import org.json.JSONException;

/* loaded from: classes9.dex */
public class o implements pp4.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f437421a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f437422b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f437423c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bundle f437424d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f437425e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ t f437426f;

    public o(t tVar, String str, int i16, String str2, Bundle bundle, boolean z16) {
        this.f437426f = tVar;
        this.f437421a = str;
        this.f437422b = i16;
        this.f437423c = str2;
        this.f437424d = bundle;
        this.f437425e = z16;
    }

    @Override // pp4.a
    public void a(AbsRequestFloatWindowPermissionDialog absRequestFloatWindowPermissionDialog) throws JSONException {
        if (absRequestFloatWindowPermissionDialog != null) {
            absRequestFloatWindowPermissionDialog.finish();
        }
        this.f437426f.l(this.f437421a, this.f437422b, this.f437423c, this.f437424d, this.f437425e);
        this.f437426f.o(false);
    }

    @Override // pp4.a
    public void b(AbsRequestFloatWindowPermissionDialog absRequestFloatWindowPermissionDialog) {
        if (absRequestFloatWindowPermissionDialog != null) {
            absRequestFloatWindowPermissionDialog.finish();
        }
    }

    @Override // pp4.a
    public void c(AbsRequestFloatWindowPermissionDialog absRequestFloatWindowPermissionDialog) {
        if (absRequestFloatWindowPermissionDialog != null) {
            absRequestFloatWindowPermissionDialog.finish();
        }
    }
}
