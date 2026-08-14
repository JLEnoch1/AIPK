package soot.jimple.infoflow.test.junit;

import static org.junit.Assert.*;

import org.junit.Test;

import soot.jimple.infoflow.callmappers.ICallerCalleeArgumentMapper;
import soot.jimple.infoflow.callmappers.IdentityCallerCalleeMapper;
import soot.jimple.infoflow.callmappers.UnknownCallerCalleeMapper;
import soot.jimple.infoflow.callmappers.ReflectionCallerCalleeMapper;

/**
 * Unit tests for caller-callee argument mappers.
 *
 * These tests verify the index mapping contract that the alias solver depends
 * on when injecting duplicate-argument aliases (e.g., caller(o, o) → both
 * callee params get the alias). The core bug was that AliasProblem used
 * caller-side indices directly to access callee-side paramLocals[]; these
 * tests confirm that the mapper correctly translates between the two domains.
 */
public class CallerCalleeMapperTests {

	// ─── IdentityCallerCalleeMapper ───────────────────────────────────

	@Test
	public void identityCalleeIndexOfCallerParameter() {
		ICallerCalleeArgumentMapper mapper = IdentityCallerCalleeMapper.INSTANCE;
		// For identity mapping, caller index == callee index
		assertEquals(0, mapper.getCalleeIndexOfCallerParameter(0));
		assertEquals(1, mapper.getCalleeIndexOfCallerParameter(1));
		assertEquals(2, mapper.getCalleeIndexOfCallerParameter(2));
	}

	@Test
	public void identityCallerIndexOfCalleeParameter() {
		ICallerCalleeArgumentMapper mapper = IdentityCallerCalleeMapper.INSTANCE;
		assertEquals(0, mapper.getCallerIndexOfCalleeParameter(0));
		assertEquals(1, mapper.getCallerIndexOfCalleeParameter(1));
		assertEquals(2, mapper.getCallerIndexOfCalleeParameter(2));
	}

	@Test
	public void identityBaseObjectRoundTrip() {
		ICallerCalleeArgumentMapper mapper = IdentityCallerCalleeMapper.INSTANCE;
		assertEquals(ICallerCalleeArgumentMapper.BASE_OBJECT,
				mapper.getCallerIndexOfCalleeParameter(ICallerCalleeArgumentMapper.BASE_OBJECT));
		assertEquals(ICallerCalleeArgumentMapper.BASE_OBJECT,
				mapper.getCalleeIndexOfCallerParameter(ICallerCalleeArgumentMapper.BASE_OBJECT));
	}

	// ─── UnknownCallerCalleeMapper ────────────────────────────────────

	@Test
	public void unknownAlwaysReturnsUnknown() {
		ICallerCalleeArgumentMapper mapper = UnknownCallerCalleeMapper.INSTANCE;
		assertEquals(ICallerCalleeArgumentMapper.UNKNOWN,
				mapper.getCalleeIndexOfCallerParameter(0));
		assertEquals(ICallerCalleeArgumentMapper.UNKNOWN,
				mapper.getCalleeIndexOfCallerParameter(1));
		assertEquals(ICallerCalleeArgumentMapper.UNKNOWN,
				mapper.getCallerIndexOfCalleeParameter(0));
	}

	@Test
	public void unknownBaseObjectReturnsUnknown() {
		ICallerCalleeArgumentMapper mapper = UnknownCallerCalleeMapper.INSTANCE;
		assertEquals(ICallerCalleeArgumentMapper.UNKNOWN,
				mapper.getCalleeIndexOfCallerParameter(ICallerCalleeArgumentMapper.BASE_OBJECT));
	}

	// ─── ReflectionCallerCalleeMapper ─────────────────────────────────

	@Test
	public void reflectionCaller0MapsToBaseObject() {
		ICallerCalleeArgumentMapper mapper = ReflectionCallerCalleeMapper.INSTANCE;
		assertEquals(ICallerCalleeArgumentMapper.BASE_OBJECT,
				mapper.getCalleeIndexOfCallerParameter(0));
	}

	@Test
	public void reflectionCaller1AndAboveMapToAllParams() {
		ICallerCalleeArgumentMapper mapper = ReflectionCallerCalleeMapper.INSTANCE;
		assertEquals(ICallerCalleeArgumentMapper.ALL_PARAMS,
				mapper.getCalleeIndexOfCallerParameter(1));
		assertEquals(ICallerCalleeArgumentMapper.ALL_PARAMS,
				mapper.getCalleeIndexOfCallerParameter(2));
	}

	@Test
	public void reflectionCalleeBaseObjectMapsToCaller0() {
		ICallerCalleeArgumentMapper mapper = ReflectionCallerCalleeMapper.INSTANCE;
		assertEquals(0, mapper.getCallerIndexOfCalleeParameter(ICallerCalleeArgumentMapper.BASE_OBJECT));
	}

	@Test
	public void reflectionCalleeParamMapsToCaller1() {
		ICallerCalleeArgumentMapper mapper = ReflectionCallerCalleeMapper.INSTANCE;
		assertEquals(1, mapper.getCallerIndexOfCalleeParameter(0));
	}

	// ─── Contract: negative/special indices must never be used as array indices ─

	@Test
	public void specialIndicesAreNegative() {
		// These values should never be used as paramLocals[] indices
		assertTrue("BASE_OBJECT must be negative",
				ICallerCalleeArgumentMapper.BASE_OBJECT < 0);
		assertTrue("ALL_PARAMS must be negative",
				ICallerCalleeArgumentMapper.ALL_PARAMS < 0);
		assertTrue("UNKNOWN must be negative",
				ICallerCalleeArgumentMapper.UNKNOWN < 0);
	}

	@Test
	public void allMappersReturnNegativeOrValidForBaseObject() {
		// Every mapper must return a negative value for BASE_OBJECT input
		// (since BASE_OBJECT is not a valid parameter index)
		ICallerCalleeArgumentMapper[] mappers = {
			IdentityCallerCalleeMapper.INSTANCE,
			UnknownCallerCalleeMapper.INSTANCE,
			ReflectionCallerCalleeMapper.INSTANCE
		};
		for (ICallerCalleeArgumentMapper mapper : mappers) {
			int result = mapper.getCalleeIndexOfCallerParameter(ICallerCalleeArgumentMapper.BASE_OBJECT);
			assertTrue("getCalleeIndexOfCallerParameter(BASE_OBJECT) must be negative, got " + result,
					result < 0);
		}
	}

	// ─── Alias solver guard logic: simulate the fixed code path ───────

	@Test
	public void identityMapperDuplicateArgs_sameCalleeIndex() {
		// For identity mapper with caller(o, o), if i=0 and callerArgIndex=1:
		// calleeArgIndex = mapper.getCalleeIndexOfCallerParameter(1) = 1
		// This is a valid, distinct callee index — alias should be propagated
		ICallerCalleeArgumentMapper mapper = IdentityCallerCalleeMapper.INSTANCE;
		int i = 0;
		int callerArgIndex = 1;
		int calleeArgIndex = mapper.getCalleeIndexOfCallerParameter(callerArgIndex);
		assertEquals(1, calleeArgIndex);
		assertNotEquals(i, calleeArgIndex); // different from original param
		assertTrue(calleeArgIndex >= 0);    // valid array index
	}

	@Test
	public void unknownMapperDuplicateArgs_returnsUnknown_skipped() {
		// For unknown mapper, getCalleeIndexOfCallerParameter returns UNKNOWN
		// The fixed code must skip this (calleeArgIndex < 0)
		ICallerCalleeArgumentMapper mapper = UnknownCallerCalleeMapper.INSTANCE;
		int calleeArgIndex = mapper.getCalleeIndexOfCallerParameter(1);
		assertEquals(ICallerCalleeArgumentMapper.UNKNOWN, calleeArgIndex);
		assertTrue("UNKNOWN index must be caught by < 0 guard", calleeArgIndex < 0);
	}

	@Test
	public void reflectionMapperDuplicateArgs_returnsAllParams_skipped() {
		// For reflection mapper, caller index 1 maps to ALL_PARAMS
		// The fixed code must skip this (calleeArgIndex < 0)
		ICallerCalleeArgumentMapper mapper = ReflectionCallerCalleeMapper.INSTANCE;
		int calleeArgIndex = mapper.getCalleeIndexOfCallerParameter(1);
		assertEquals(ICallerCalleeArgumentMapper.ALL_PARAMS, calleeArgIndex);
		assertTrue("ALL_PARAMS index must be caught by < 0 guard", calleeArgIndex < 0);
	}
}
