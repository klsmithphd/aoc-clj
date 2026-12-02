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

;; Puzzle solutions
(defn part1
  [program]
  (program-distance program))

(defn part2
  [_]
  :not-implemented)
