# Network Protocol v2

This document goes over the change of protocol used by this mod in the update `v1.1.0`.

## Protocol v1

During the development of the first version, the idea of a provider that shows the remaining burn time of blaze burners was raised. The idea was considered interesting and was eventually implemented.

Unlike the other providers at the time, this provider needed values that the client did not own. Create do not share with clients this data, since they don't need it. However, this mod needs the value to be able to display the accurate time. This lead to the creation of the first network protocol.

As the need was pretty simple, the protocol was also pretty simple. The client would request the value by sending the class name and the field path. The server would then compute the appropriate value and send it back to the client.

Although it worked perfectly fine, it led to a big issue: the server **would not** check if the content was allowed or not. In other words, anyone sending packets of this type could access any value on the server, even if they were not needed for a provider.

Needless to say that it has to change, due to security reasons.

## Protocol v2

On December 15th 2026, a new protocol was released. This protocol, although limiting, would allow for a more secure environment.

Instead of requesting raw data, the client would instead request data *of* a given identifier. This improved security by hard-coding the allowed paths and syncing them between the server and the client.

However, switching to this protocol is not without its flaws. Any version prior to `v1.1.0` **will not** work with that version. This means that everyone with these mods would have to update everyone's mods to that version.

Fortunately, this break is only mandatory due to the new protocol. When the mod adds new server-side providers, the server will need to be **at least** on the first version of the mod that added it. For example, if the server is on `v1.4.0` and the client asks for a provider added on `v1.2.0`, the server will be able to answer perfectly fine. However, any provider added after `v1.4.0` will not work.
