/*******************************************************************************
 * Copyright (c) 2026 Contributors to the Eclipse Foundation.
 * This program and the accompanying materials
 * are made available under the terms of the Eclipse Public License 2.0
 * which accompanies this distribution, and is available at
 * https://www.eclipse.org/legal/epl-2.0/
 *
 * SPDX-License-Identifier: EPL-2.0
 *******************************************************************************/
package org.eclipse.tycho.packaging;

import java.io.File;
import java.util.List;

import org.apache.maven.project.MavenProject;
import org.eclipse.tycho.TychoConstants;
import org.eclipse.tycho.core.osgitools.DefaultReactorProject;

final class AdditionalBundleRootDirectories {

	private AdditionalBundleRootDirectories() {
	}

	static List<File> of(MavenProject project) {
		if (DefaultReactorProject.adapt(project)
				.getContextValue(TychoConstants.CTX_ADDITIONAL_BUNDLE_ROOT_DIRECTORIES) instanceof List<?> directories) {
			return directories.stream().filter(File.class::isInstance).map(File.class::cast).toList();
		}
		return List.of();
	}
}
