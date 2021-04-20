/*
 * Java Genetic Algorithm Library (@__identifier__@).
 * Copyright (c) @__year__@ Franz Wilhelmstötter
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 *
 * Author:
 *    Franz Wilhelmstötter (franz.wilhelmstoetter@gmail.com)
 */

import com.fasterxml.jackson.databind.ObjectMapper;
import io.jenetics.*;
import io.jenetics.engine.*;
import io.jenetics.internal.collection.Array;
import io.jenetics.internal.collection.ArrayISeq;
import io.jenetics.util.ISeq;

import static io.jenetics.engine.EvolutionResult.toBestPhenotype;
import java.io.IOException;
import java.sql.Time;
import java.util.ArrayList;
import java.util.function.Function;

import static java.lang.String.format;
import static java.lang.System.getProperty;
import static java.util.Objects.requireNonNull;


public final class Organizador
	implements Problem<ISeq<Grupo>, EnumGene<Grupo>, Integer>
{

	private final ISeq<Grupo> _points;
	private int numMaterias=3;


	public Organizador(final ISeq<Grupo> points) {
		_points = requireNonNull(points);
	}

	public void setNumMaterias(int numMaterias) {
		this.numMaterias = numMaterias;
	}

	@Override
	public Codec<ISeq<Grupo>, EnumGene<Grupo>> codec() {
		return Codecs.ofSubSet(_points,numMaterias);
	}

	@Override
	public Function<ISeq<Grupo>, Integer> fitness() {
		return horario ->{
			int a = 1;
			for (Grupo mat: horario
				 ) {
				a += mat.choques(horario);
				a += mat.comparar(horario);
			}
			return -a;
		};
	}




	// Return the district capitals, we want to visit.
	public static ISeq<Grupo> grupos() throws IOException {
		ObjectMapper mapper = new ObjectMapper();
		Grupo[] grupos;
		grupos = mapper.readValue(Evolucionador.json, Grupo[].class);
		ISeq<Grupo> materias = new ArrayISeq<>( Array.ofLength(0));
		for (Grupo grupo:grupos
			 ) {
			materias = materias.append(grupo);
		}
/*
		ArrayList<Periodo> periodos = new ArrayList<>();
		periodos.add(new Periodo("lunes",new Time(6,45,0), new Time(8,15,0)));
		periodos.add(new Periodo("martes",new Time(6,45,0), new Time(8,15,0)));
		periodos.add(new Periodo("viernes",new Time(6,45,0), new Time(8,15,0)));
		materias = materias.append(new Grupo(periodos, "intro"));
		periodos = new ArrayList<>();
		periodos.add(new Periodo("Lunes",new Time(8,15,0), new Time(9,45,0)));
		periodos.add(new Periodo("Martes",new Time(8,15,0), new Time(9,45,0)));
		periodos.add(new Periodo("Viernes",new Time(8,15,0), new Time(9,45,0)));
		materias = materias.append(new Grupo(periodos, "intro"));
		periodos = new ArrayList<>();
		periodos.add(new Periodo("Lunes",new Time(6,45,0), new Time(8,15,0)));
		periodos.add(new Periodo("Martes",new Time(6,45,0), new Time(8,15,0)));
		periodos.add(new Periodo("Viernes",new Time(6,45,0), new Time(8,15,0)));
		materias = materias.append(new Grupo(periodos, "elementos"));
		periodos = new ArrayList<>();
		periodos.add(new Periodo("Lunes",new Time(9,45,0), new Time(11,15,0)));
		periodos.add(new Periodo("Martes",new Time(9,45,0), new Time(11,15,0)));
		periodos.add(new Periodo("Viernes",new Time(9,45,0), new Time(11,15,0)));
		materias = materias.append(new Grupo(periodos,"calculo"));
		periodos = new ArrayList<>();

		periodos.add(new Periodo("Lunes",new Time(9,45,0), new Time(11,15,0)));
		periodos.add(new Periodo("Martes",new Time(9,45,0), new Time(11,15,0)));
		periodos.add(new Periodo("Viernes",new Time(9,45,0), new Time(11,15,0)));
		materias = materias.append(new Grupo(periodos,"algoritmos"));*/
		return materias;
	}

}
