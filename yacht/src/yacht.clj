(ns yacht)

(def multiples {:ones   1
                :twos   2
                :threes 3
                :fours  4
                :fives  5
                :sixes  6})

(defmulti compute-score
          "Compute the score for the dice values, matching on category"
          (fn [category dice] [category]))

(defmethod compute-score ["yacht"] [_ dice]
  (if (= 1 (count (set dice)))
    50
    0))

(defn- count-multiples [category dice]
  (count (filter #(= % ((keyword category) multiples)) dice)))

(defmethod compute-score ["ones"] [category dice]
  (count-multiples category dice))
(defmethod compute-score ["twos"] [category dice]
  (* 2 (count-multiples category dice)))
(defmethod compute-score ["threes"] [category dice]
  (* 3 (count-multiples category dice)))
(defmethod compute-score ["fours"] [category dice]
  (* 4 (count-multiples category dice)))
(defmethod compute-score ["fives"] [category dice]
  (* 5 (count-multiples category dice)))
(defmethod compute-score ["sixes"] [category dice]
  (* 6 (count-multiples category dice)))

(defmethod compute-score ["full house"] [_ dice]
  (let [f (vals (frequencies dice))]
    (if (= (sort f) '(2 3))
      (apply + dice)
      0)))

(defmethod compute-score ["four of a kind"] [_ dice]
  (let [f (vals (frequencies dice))]
    (if (or (= f '(1 4)) (= f '(4 1)) (= f '(5)))
      (* 4 (apply max dice))
      0)))

(defmethod compute-score ["little straight"] [_ dice]
  (if (= (sort dice) '(1 2 3 4 5))
    30
    0))

(defmethod compute-score ["big straight"] [_ dice]
  (if (= (sort dice) '(2 3 4 5 6))
    30
    0))

(defmethod compute-score ["choice"] [_ dice]
  (apply + dice))

(defmethod compute-score :default [category dice]
  0)

(defn score
  "Given five dice and a category, it returns the score of the dice
  for that category."
  [dice category]
  (compute-score category dice))


;; Shorter version


;(defn- sum-ns [dice n]
;  (reduce + (filter #(= % n) dice)))
;
;(defn score
;  "Given five dice and a category, it returns the score of the dice
;  for that category."
;  [dice category]
;  (case category
;    "choice" (reduce + dice)
;    "ones" (sum-ns dice 1)
;    "twos" (sum-ns dice 2)
;    "threes" (sum-ns dice 3)
;    "fours" (sum-ns dice 4)
;    "fives" (sum-ns dice 5)
;    "sixes" (sum-ns dice 6)
;    "four of a kind" (->> (frequencies dice)
;                          (keep (fn [[n f]] (when (>= f 4) (* 4 n))))
;                          (reduce +))
;    "full house" (if (= (sort (vals (frequencies dice))) '(2 3)) (reduce + dice) 0)
;    "little straight" (if (= (sort dice) [1 2 3 4 5]) 30 0)
;    "big straight" (if (= (sort dice) [2 3 4 5 6]) 30 0)
;    "yacht" (if (= (count (distinct dice)) 1) 50 0)))