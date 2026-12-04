/*
 * Copyright (c) 2026, vividflash
 * All rights reserved.
 *
 * Redistribution and use in source and binary forms, with or without
 * modification, are permitted provided that the following conditions are met:
 *
 * 1. Redistributions of source code must retain the above copyright notice, this
 *    list of conditions and the following disclaimer.
 * 2. Redistributions in binary form must reproduce the above copyright notice,
 *    this list of conditions and the following disclaimer in the documentation
 *    and/or other materials provided with the distribution.
 *
 * THIS SOFTWARE IS PROVIDED BY THE COPYRIGHT HOLDERS AND CONTRIBUTORS "AS IS" AND
 * ANY EXPRESS OR IMPLIED WARRANTIES, INCLUDING, BUT NOT LIMITED TO, THE IMPLIED
 * WARRANTIES OF MERCHANTABILITY AND FITNESS FOR A PARTICULAR PURPOSE ARE
 * DISCLAIMED. IN NO EVENT SHALL THE COPYRIGHT HOLDER OR CONTRIBUTORS BE LIABLE FOR
 * ANY DIRECT, INDIRECT, INCIDENTAL, SPECIAL, EXEMPLARY, OR CONSEQUENTIAL DAMAGES
 * (INCLUDING, BUT NOT LIMITED TO, PROCUREMENT OF SUBSTITUTE GOODS OR SERVICES;
 * LOSS OF USE, DATA, OR PROFITS; OR BUSINESS INTERRUPTION) HOWEVER CAUSED AND ON
 * ANY THEORY OF LIABILITY, WHETHER IN CONTRACT, STRICT LIABILITY, OR TORT
 * (INCLUDING NEGLIGENCE OR OTHERWISE) ARISING IN ANY WAY OUT OF THE USE OF THIS
 * SOFTWARE, EVEN IF ADVISED OF THE POSSIBILITY OF SUCH DAMAGE.
 */
package com.vividflash.dvdbounce;

// The settings the overlay draws with, read from config once on startUp and on each config change
// so the frame path reads fields instead of calling the config proxy. Immutable, and swapped as one
// reference, so a frame never sees half of an edit.
final class RenderSettings
{
    final boolean itemEnabled;
    final boolean customEnabled;
    final boolean anyEnabled;
    final FpsMode fpsMode;
    final int itemSize;
    final int itemOpacity;
    final BounceSpeed itemSpeed;
    final boolean itemColourShift;
    final int customSize;
    final int customOpacity;
    final BounceSpeed customSpeed;
    final boolean customColourShift;

    RenderSettings(DvdBounceConfig config)
    {
        itemEnabled = config.itemEnabled();
        customEnabled = config.customEnabled();
        anyEnabled = itemEnabled || customEnabled;
        fpsMode = config.fpsMode();
        itemSize = config.itemSize();
        itemOpacity = config.itemOpacity();
        itemSpeed = config.itemSpeed();
        itemColourShift = config.itemColourShift();
        customSize = config.customSize();
        customOpacity = config.customOpacity();
        customSpeed = config.customSpeed();
        customColourShift = config.customColourShift();
    }
}
