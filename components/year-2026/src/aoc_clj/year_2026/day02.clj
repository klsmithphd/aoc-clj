(ns aoc-clj.year-2026.day02
  "Solution to https://adventofcode.com/2026/day/2")

;; Constants
(def start "r")

(def positions
  "Recurring positions for each of the repeating color instructions"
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
(defn position-pairs
  "Returns all the pairwise steps generated from executing the program"
  [program]
  (partition 2 1 (str start program)))

(defn move-distance
  "Returns the distance between two positions in a pair"
  [[a b]]
  (let [d (mod (- (positions b) (positions a)) 6)]
    (if (zero? d)
      6
      d)))

(defn total-distance
  "For any collection of pairwise positions, computes the total distance covered"
  [position-pairs]
  (->> position-pairs
       (map move-distance)
       (reduce +)))

(defn program-distance
  "Returns the total distance for executing the program sequentially from the start"
  [program]
  (->> program
       position-pairs
       total-distance))

(defn longest-move
  "Given the `available` waypoint instructions (a map of commands and their remaining
   counts) and the `current` position, return the next waypoint command that results
   in moving the longest distance "
  [curr available]
  (if (seq available)
    (key (apply max-key #(move-distance [curr (key %)]) available))
    nil))

(defn take-next-move
  "Given a vector of the current position and the remaining available waypoint instructions,
   return an updated vector with the next position and an updated available waypoint
   instruction-count map"
  [[curr available]]
  (if (seq available)
    (let [move (longest-move curr available)]
      [move
       (if (= 1 (available move))
         (dissoc available move)
         (update available move dec))])
    [nil {}]))

(defn longest-moves
  "Returns a sequence of each of the positions visited by rearranging the program
   to always take the longest next step"
  [program]
  (->> [(first start) (frequencies program)]
       (iterate take-next-move)
       (take-while first)
       (map first)))

(defn longest-moves-distance
  "Returns the total distance achieved rearranging the program to always take the longest
   next available move"
  [program]
  (->> program
       longest-moves
       (partition 2 1)
       total-distance))

;; Puzzle solutions
(defn part1
  "Starting at a red waypoint, what distance would the program cause the robot to travel?"
  [program]
  (program-distance program))

(defn part2
  "Starting at a red waypoint, what distance would the rearranged program cause the robot to travel?"
  [program]
  (longest-moves-distance program))
