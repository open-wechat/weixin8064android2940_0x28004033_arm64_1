package ys0;

import com.tencent.maas.MJMaasCore;
import com.tencent.maas.model.MJTemplateMetadata;

/* loaded from: classes6.dex */
public final class j implements MJMaasCore.TemplateServiceProvider {

    /* renamed from: a, reason: collision with root package name */
    public static final j f439122a = new j();

    @Override // com.tencent.maas.MJMaasCore.TemplateServiceProvider
    public final MJTemplateMetadata onRequestTemplateMetadata(String templateId) {
        kotlin.jvm.internal.o.g(templateId, "templateId");
        return (MJTemplateMetadata) kotlinx.coroutines.l.f(null, new i(templateId, null), 1, null);
    }
}
