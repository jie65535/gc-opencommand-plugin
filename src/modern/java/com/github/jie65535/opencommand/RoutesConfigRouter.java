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
import io.javalin.config.RoutesConfig;

/** Adapter for the Javalin 7 route configuration API. */
public final class RoutesConfigRouter implements Router {
    @Override
    public void applyRoutes(RoutesConfig routes) {
        routes.post("/opencommand/api", OpenCommandPlugin.httpHandler());
    }
}
