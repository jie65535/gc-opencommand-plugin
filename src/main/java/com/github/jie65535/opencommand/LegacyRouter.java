/*
 * gc-opencommand
 * Copyright (C) 2022  jie65535
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU Affero General Public License as published
 * by the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 */
package com.github.jie65535.opencommand;

import emu.grasscutter.server.http.Router;
import io.javalin.Javalin;

/** Adapter for the Grasscutter Router API used before Javalin 7. */
public final class LegacyRouter implements Router {
    @Override
    public void applyRoutes(Javalin javalin) {
        javalin.post("/opencommand/api", OpenCommandPlugin.httpHandler());
    }
}
