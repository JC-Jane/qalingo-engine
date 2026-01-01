/**
 * Local minimal stub replacing the dead net.sourceforge.wurfl:wurfl:1.4.2 artifact
 * (removed from Maven Central). Only the surface used by qalingo's web layer is kept.
 * Device detection is not exercised by the persistence tests this build targets.
 */
package net.sourceforge.wurfl.core;

public interface Device {

    String getCapability(String name);

    String getVirtualCapability(String name);

    Object getVirtualCapabilities();

}
