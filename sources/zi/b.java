package zi;

import com.tencent.mm.accessibility.feature.IAccExptService;
import com.tencent.mm.modelbase.p0;
import com.tencent.mm.modelbase.q0;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.reflect.InvocationTargetException;
import java.util.Map;
import ph5.n0;
import r53.a4;
import vn.w0;

/* loaded from: classes6.dex */
public final class b implements a4 {
    @Override // r53.a4
    public q0 B6(String str, Map map, p0 p0Var) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        m2.j("MicroMsg.AccStrikeNewXmlConsumer", "consumeNewXml start!!", null);
        if (map == null) {
            m2.j("MicroMsg.AccStrikeNewXmlConsumer", "values is null", null);
            return null;
        }
        m2.j("MicroMsg.AccStrikeNewXmlConsumer", "consumeNewXml start!!: ".concat(n0.e0(map.entrySet(), null, null, null, 0, null, a.f444937d, 31, null)), null);
        vn4.a aVar = new vn4.a();
        aVar.fromXmlMap(map);
        if (!vc5.h.f380943a.a(aVar.o(), w0.k(), "MicroMsg.AccStrikeNewXmlConsumer", false)) {
            m2.j("MicroMsg.AccStrikeNewXmlConsumer", "consumeNewXml err!! deviceId check fail", null);
            return null;
        }
        ((IAccExptService) bv4.n0.c(IAccExptService.class)).onReceiveStrikeMsg(aVar);
        m2.j("MicroMsg.AccStrikeNewXmlConsumer", "consumeNewXml success!!", null);
        return null;
    }
}
