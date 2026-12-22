package com.cavernsbrewin.fluid;

import umpaz.brewinandchewin.neoforge.fluid.BnCFluidType;

public final class CavernFluidType extends BnCFluidType {
    private final int tint;

    public CavernFluidType(int tint) {
        this.tint = tint;
    }

    public int tint() {
        return tint;
    }
}
