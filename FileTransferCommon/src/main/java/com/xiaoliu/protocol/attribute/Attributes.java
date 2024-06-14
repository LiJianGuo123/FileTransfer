package com.xiaoliu.protocol.attribute;

import com.xiaoliu.protocol.request.LoginPacket;
import com.xiaoliu.protocol.session.Session;
import io.netty.util.AttributeKey;

public interface Attributes {

	AttributeKey<Session> SESSION = AttributeKey.newInstance("session");

	AttributeKey<LoginPacket> userAttr = AttributeKey.newInstance("user");

}
