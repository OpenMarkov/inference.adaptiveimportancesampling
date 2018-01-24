/*
 * Copyright 2012 CISIAD, UNED, Spain Licensed under the European Union Public
 * Licence, version 1.1 (EUPL) Unless required by applicable law, this code is
 * distributed on an "AS IS" basis, WITHOUT WARRANTIES OF ANY KIND.
 */
package org.openmarkov.inference.adaptiveImportanceSampling;

import java.util.HashMap;
import java.util.List;

import org.openmarkov.core.exception.IncompatibleEvidenceException;
import org.openmarkov.core.exception.NotEvaluableNetworkException;
import org.openmarkov.core.exception.UnexpectedInferenceException;
import org.openmarkov.core.inference.InferenceAlgorithm;
import org.openmarkov.core.model.network.ProbNet;
import org.openmarkov.core.model.network.Variable;
import org.openmarkov.core.model.network.constraint.PNConstraint;
import org.openmarkov.core.model.network.potential.StrategyTree;
import org.openmarkov.core.model.network.potential.Potential;
import org.openmarkov.core.model.network.potential.TablePotential;
import org.openmarkov.core.model.network.type.NetworkType;

public class AdaptiveImportanceSampling extends InferenceAlgorithm
{
    public AdaptiveImportanceSampling (ProbNet probNet)
        throws NotEvaluableNetworkException
    {
        super (probNet);
    }

    @Override protected List<NetworkType> getPossibleNetworkTypes() {
        return null;
    }

    @Override protected List<PNConstraint> getAdditionalConstraints() {
        return null;
    }
}
