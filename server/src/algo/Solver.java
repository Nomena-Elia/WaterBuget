package algo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Set;
import java.util.function.Function;

import utils.Node;
import utils.State;

public class Solver {
    private int target;
    private int[] recipQuantity;
    private List<Function<State, State>> rules;

    public int getTarget() {
        return target;
    }

    public void setTarget(int target) {
        this.target = target;
    }

    public int[] getRecipQuantity() {
        return recipQuantity;
    }

    public void setRecipQuantity(int[] recipQuantity) {
        this.recipQuantity = recipQuantity;
    }

    public Solver() {
        rules = List.of(
                (s) -> new State(0, s.b()),
                (s) -> new State(s.a(), 0),
                (s) -> new State(recipQuantity[0], s.b()),
                (s) -> new State(s.a(), recipQuantity[1]),
                (s) -> {
                    int t = Math.min(s.a(), recipQuantity[1] - s.b());
                    return new State(s.a() - t, s.b() + t);
                },
                (s) -> {
                    int t = Math.min(s.b(), recipQuantity[0] - s.a());
                    return new State(s.a() + t, s.b() - t);
                });
    }

    public Solver(int target, int[] quantity) {
        setTarget(target);
        setRecipQuantity(quantity);
        rules = List.of(
                (s) -> new State(0, s.b()),
                (s) -> new State(s.a(), 0),
                (s) -> new State(recipQuantity[0], s.b()),
                (s) -> new State(s.a(), recipQuantity[1]),
                (s) -> {
                    int t = Math.min(s.a(), recipQuantity[1] - s.b());
                    return new State(s.a() - t, s.b() + t);
                },
                (s) -> {
                    int t = Math.min(s.b(), recipQuantity[0] - s.a());
                    return new State(s.a() + t, s.b() - t);
                });
    }

    public void generateState(State state, Map<State, Integer> visited, Set<State> ret) {
        ret.clear();
        // Set<State> ret = new HashSet<>();
        for (var op : rules) {
            State newState = op.apply(state);
            if (visited.get(newState) == null) {
                ret.add(newState);
            }
        }
        // return ret;
    }

    private static int pgcd(int a, int b) {
        if (b == 0) {
            return a;
        }
        return pgcd(b, a % b);
    }

    private List<State> buildPath(Map<State, State> predecesseurs, Map<State, Integer> pi, int cible) {
        State meilleurEtatCible = null;
        int minDistance = Integer.MAX_VALUE;
        for (State state : predecesseurs.keySet()) {
            if (state.a() == cible || state.b() == cible) {
                int distanceCourante = pi.getOrDefault(state, Integer.MAX_VALUE);
                if (distanceCourante < minDistance) {
                    minDistance = distanceCourante;
                    meilleurEtatCible = state;
                }
            }
        }
        if (meilleurEtatCible == null) {
            return Collections.emptyList();
        }
        List<State> chemin = new ArrayList<>();
        State etatCourant = meilleurEtatCible;
        while (etatCourant != null) {
            chemin.add(etatCourant);
            etatCourant = predecesseurs.get(etatCourant);
        }
        Collections.reverse(chemin);
        return chemin;
    }

    public List<State> solve() {
        int pgcd = pgcd(recipQuantity[0], recipQuantity[1]);
        if (target % pgcd != 0 || target > Math.max(recipQuantity[0], recipQuantity[1])) {
            return new ArrayList<>();
        }
        Map<State, Integer> pi = new HashMap<>();
        Map<State, State> predecessors = new HashMap<>();
        Set<State> successors = new HashSet<>();
        // Map<State, Integer> cost = new HashMap<>();
        Map<State, Integer> visited = new HashMap<>();
        State init = new State(0, 0);
        pi.put(init, 0);
        // visited.put(init, 1);
        PriorityQueue<Node> pq = new PriorityQueue<>();
        pq.add(new Node(init, 0));
        while (!pq.isEmpty()) {
            Node current = pq.poll();
            State state = current.state();
            int sPi = current.pi();
            if (visited.get(state) != null) {
                continue;
            }
            // if (state.isSolved(target)) {
            // break;
            // }
            visited.put(state, 1);
            generateState(state, visited, successors);
            for (State s : successors) {
                if (visited.get(s) != null) {
                    continue;
                }
                int cost = 1;
                int newCost = sPi + cost;
                int piState = pi.getOrDefault(s, Integer.MAX_VALUE);
                if (newCost < piState) {
                    pi.put(s, newCost);
                    predecessors.put(s, state);
                    pq.add(new Node(s, newCost));
                }
            }
        }
        return buildPath(predecessors, pi, target);
    }

}
