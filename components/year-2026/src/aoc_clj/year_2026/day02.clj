(ns aoc-clj.year-2026.day02
  "Solution to https://adventofcode.com/2026/day/2"
  (:require [clojure.string :as str]
            [aoc-clj.util.interface :as u]))

;; Constants
(def positions
  {\r 0
   \o 1
   \y 2
   \g 3
   \b 4
   \v 5})

;; Input parsing
(defn parse
  [input]
  (first input))

;; Puzzle logic
(defn moves
  [program]
  (partition 2 1 (str "r" program)))

(defn move-distance
  [[a b]]
  (let [d (mod (- (positions b) (positions a)) 6)]
    (if (zero? d)
      6
      d)))

(defn program-distance
  [program]
  (->> program
       moves
       (map move-distance)
       (reduce +)))

(defn available-moves
  [program]
  (frequencies program))

(defn longest-move
  [curr available]
  (key (apply max-key #(move-distance [curr (key %)]) available)))

(defn take-next-move
  [[curr available]]
  (let [move (longest-move curr available)]
    [move
     (if (= 1 (available move))
       (dissoc available move)
       (update available move dec))]))

(defn longest-moves
  [program]
  (let [available (available-moves program)
        start     \r
        [head tail] (split-with #(seq (second %))
                                (iterate take-next-move [start available]))]
    (map first (concat head (take 1 tail)))))

(defn longest-moves-distance
  [program]
  (->> program
       longest-moves
       (partition 2 1)
       (map move-distance)
       (reduce +)))

;; Puzzle solutions
(defn part1
  [program]
  (program-distance program))

(defn part2
  [program]
  (longest-moves-distance program))
