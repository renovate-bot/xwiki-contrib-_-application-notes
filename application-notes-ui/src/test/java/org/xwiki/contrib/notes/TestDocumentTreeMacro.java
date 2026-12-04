/*
 * See the NOTICE file distributed with this work for additional
 * information regarding copyright ownership.
 *
 * This is free software; you can redistribute it and/or modify it
 * under the terms of the GNU Lesser General Public License as
 * published by the Free Software Foundation; either version 2.1 of
 * the License, or (at your option) any later version.
 *
 * This software is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE. See the GNU
 * Lesser General Public License for more details.
 *
 * You should have received a copy of the GNU Lesser General Public
 * License along with this software; if not, write to the Free
 * Software Foundation, Inc., 51 Franklin St, Fifth Floor, Boston, MA
 * 02110-1301 USA, or see the FSF site: http://www.fsf.org.
 */
package org.xwiki.contrib.notes;

import java.util.ArrayList;
import java.util.List;

import javax.inject.Named;
import javax.inject.Singleton;

import org.xwiki.component.annotation.Component;
import org.xwiki.rendering.block.Block;
import org.xwiki.rendering.macro.AbstractMacro;
import org.xwiki.rendering.transformation.MacroTransformationContext;

import static java.util.Collections.emptyList;

/**
 * Stand-in for the {@code documentTree} macro, recording the {@code root} parameter of each call.
 *
 * @version $Id$
 */
@Component
@Named("documentTree")
@Singleton
public class TestDocumentTreeMacro extends AbstractMacro<TestDocumentTreeMacro.Parameters>
{
    /**
     * The subset of the {@code documentTree} macro parameters used by the Notes application.
     */
    public static class Parameters
    {
        private String root;

        private boolean showTranslations;

        private boolean showAttachments;

        /**
         * @return the root of the tree
         */
        public String getRoot()
        {
            return this.root;
        }

        /**
         * @param root the root of the tree
         */
        public void setRoot(String root)
        {
            this.root = root;
        }

        /**
         * @return whether translations are displayed
         */
        public boolean isShowTranslations()
        {
            return this.showTranslations;
        }

        /**
         * @param showTranslations whether translations are displayed
         */
        public void setShowTranslations(boolean showTranslations)
        {
            this.showTranslations = showTranslations;
        }

        /**
         * @return whether attachments are displayed
         */
        public boolean isShowAttachments()
        {
            return this.showAttachments;
        }

        /**
         * @param showAttachments whether attachments are displayed
         */
        public void setShowAttachments(boolean showAttachments)
        {
            this.showAttachments = showAttachments;
        }
    }

    private final List<String> roots = new ArrayList<>();

    /**
     * Default constructor.
     */
    public TestDocumentTreeMacro()
    {
        super("Document Tree", "Test stand-in", Parameters.class);
    }

    @Override
    public boolean supportsInlineMode()
    {
        return true;
    }

    @Override
    public List<Block> execute(Parameters parameters, String content, MacroTransformationContext context)
    {
        this.roots.add(parameters.getRoot());
        return emptyList();
    }

    /**
     * @return the {@code root} parameter of every call, in call order
     */
    public List<String> getRoots()
    {
        return this.roots;
    }
}
