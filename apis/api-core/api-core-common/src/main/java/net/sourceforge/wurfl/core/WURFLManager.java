/**
 * Local minimal stub replacing the dead net.sourceforge.wurfl:wurfl:1.4.2 artifact.
 * Only the surface used by qalingo's web layer is kept.
 */
package net.sourceforge.wurfl.core;

import javax.servlet.http.HttpServletRequest;

public interface WURFLManager {

    Device getDeviceForRequest(HttpServletRequest request);

}
